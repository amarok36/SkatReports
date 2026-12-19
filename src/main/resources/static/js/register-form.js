const form = document.getElementById('registerForm');
const errorMessage = document.getElementById('errorMessage');

const login = document.getElementById('login');
const password = document.getElementById('password');
const retypePassword = document.getElementById('retype_password');
const fullName = document.getElementById('full_name');
const dateOfBirth = document.getElementById('date_of_birth');
const positionSelect = document.getElementById('position_id');
const personnelNumber = document.getElementById('personnel_number');

login.addEventListener('keydown', (e) => inputNumLat(e));
password.addEventListener('keydown', (e) => inputNumLat(e));
retypePassword.addEventListener('keydown', (e) => inputNumLat(e));
fullName.addEventListener('keydown', (e) => inputRus(e, fullName));
personnelNumber.addEventListener('keydown', (e) => inputNumRus(e));

async function loadPositions() {
    try {
        const response = await fetch('/api/v1/positions');

        if (!response.ok) {
            throw new Error('HTTP ' + response.status);
        }

        const positions = await response.json();

        positions.forEach(p => {
            const opt = document.createElement('option');
            opt.value = p.id;
            opt.textContent = p.title;
            positionSelect.appendChild(opt);
        });
    } catch (e) {
        console.error('Не удалось загрузить список должностей', e);
        showError('Не удалось загрузить список должностей');
    }
}

document.addEventListener('DOMContentLoaded', loadPositions);

form.addEventListener('submit', async (event) => {

    event.preventDefault();
    hideError();

    const userData = {
        login: login.value.trim(),
        password: password.value.trim(),
        retypePassword: retypePassword.value.trim(),
        fullName: fullName.value.trim(),
        dateOfBirth: dateOfBirth.value,
        positionId: positionSelect.value ? Number(positionSelect.value) : null,
        personnelNumber: personnelNumber.value.trim()
    };

    try {
        const response = await fetch('/api/v1/auth/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(userData)
        });

        if (response.ok) {
            window.location.href = '/html/index.html';
            return;
        }

        let errorText;
        if (response.status >= 500) {
            errorText = 'Ошибка сервера. Попробуйте зарегистрироваться позже';
        } else {
            errorText = (await readErrorBody(response))
                || ('Ошибка сервера (' + response.status + ')');
        }
        showError(errorText);

    } catch (e) {
        console.error('Ошибка:', e);
        showError('Нет связи с сервером. Проверьте соединение и попробуйте снова');
    }
});
