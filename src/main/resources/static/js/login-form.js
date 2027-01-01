const form = document.getElementById('loginForm');
const errorMessage = document.getElementById('errorMessage');
const submitBtn = form.querySelector('.login-btn');

const login = document.getElementById('login');
const password = document.getElementById('password');

login.addEventListener('keydown', (e) => inputNumLat(e));
password.addEventListener('keydown', (e) => inputNumLat(e));

function setLoading(isLoading) {
    submitBtn.disabled = isLoading;
}

form.addEventListener('submit', async (event) => {
    event.preventDefault();
    hideError();
    setLoading(true);

    const userData = {
        login: login.value.trim(),
        password: password.value.trim(),
    };

    if (!userData.login || !userData.password) {
        showError('Введите логин и пароль');
        setLoading(false);
        return;
    }

    try {
        const response = await fetch('/api/v1/auth/login', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(userData)
        });

        if (response.ok) {
            try {
                const meResponse = await fetch('/api/v1/users/me', {method: 'GET'});

                if (meResponse.ok) {
                    const user = await meResponse.json();

                    if (user.role === 'ADMIN') {
                        window.location.href = '/html/admin.html';
                    } else {
                        window.location.href = '/html/index.html';
                    }
                    return;
                }
            } catch (e) {
                console.error('Не удалось определить роль пользователя:', e);
            }
            window.location.href = '/html/login.html';
            return;
        }

        let errorText;

        if (response.status === 401 || response.status === 403) {
            errorText = (await readErrorBody(response)) || 'Неверный логин или пароль';
        } else if (response.status >= 500) {
            errorText = 'Ошибка сервера. Попробуйте позже';
        } else {
            errorText = (await readErrorBody(response)) || ('Ошибка сервера (' + response.status + ')');
        }

        showError(errorText);
    } catch (e) {
        console.error('Ошибка fetch:', e);
        showError('Нет связи с сервером. Проверьте соединение и попробуйте снова');
    } finally {
        setLoading(false);
    }
});