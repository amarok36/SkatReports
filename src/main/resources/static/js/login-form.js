const form = document.getElementById('loginForm');
const errorMessage = document.getElementById('errorMessage');
const submitBtn = form.querySelector('.login-btn');

function showError(text) {
    errorMessage.textContent = text;
    errorMessage.classList.add('visible');
}

function hideError() {
    errorMessage.textContent = '';
    errorMessage.classList.remove('visible');
}

function setLoading(isLoading) {
    submitBtn.disabled = isLoading;
}

async function readErrorBody(response) {
    try {
        const contentType = response.headers.get('Content-Type') || '';
        if (contentType.includes('application/json')) {
            const body = await response.json();
            if (body && typeof body.error === 'string' && body.error.trim() !== '') {
                return body.error;
            }
        }
    } catch (_) {

    }
    return null;
}

form.addEventListener('submit', async (event) => {
    event.preventDefault();
    hideError();
    setLoading(true);

    const login = document.getElementById('login').value.trim();
    const password = document.getElementById('password').value;

    if (!login || !password) {
        showError('Введите логин и пароль');
        setLoading(false);
        return;
    }

    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ login, password })
        });

        if (response.ok) {
            window.location.href = '/html/index.html';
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