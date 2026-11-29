async function loadUserInfo() {
    try {
        const response = await fetch('/api/user/me', {
            method: 'GET',
            credentials: 'same-origin'
        });

        if (response.status === 401 || response.status === 403) {
            // токен отсутствует или протух - на логин
            window.location.href = '/login';
            return;
        }

        if (!response.ok) {
            throw new Error('HTTP ' + response.status);
        }

        const data = await response.json();

        const nameEl = document.getElementById('userName');
        const roleEl = document.getElementById('userRole');

        if (data.fullName) {
            nameEl.textContent = data.login
                ? `${data.fullName} (${data.login})`
                : data.fullName;
        } else {
            nameEl.textContent = data.login || 'Пользователь';
        }

        const roleMap = {
            'ADMIN': 'Администратор',
            'USER': 'Исполнитель'
        };
        const roleText = roleMap[data.role] || data.role || '';

        if (data.positionTitle) {
            roleEl.textContent = `${data.positionTitle} / ${roleText}`;
        } else {
            roleEl.textContent = roleText;
        }
    } catch (e) {
        console.error('Не удалось загрузить данные пользователя:', e);
        const nameEl = document.getElementById('userName');
        if (nameEl) nameEl.textContent = 'Ошибка загрузки';
    }
}

async function logout() {
    try {
        await fetch('/api/auth/logout', {
            method: 'POST',
            credentials: 'same-origin'
        });
    } catch (e) {
    }
    window.location.href = '/login';
}

document.getElementById('logoutBtn').addEventListener('click', logout);

loadUserInfo();