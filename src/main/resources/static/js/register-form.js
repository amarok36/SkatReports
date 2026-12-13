const form = document.getElementById('registerForm');
const submitBtn = form.querySelector('.login-btn');
const positionSelect = document.getElementById('position_id');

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
        submitBtn.disabled = true;
    }
}

document.addEventListener('DOMContentLoaded', loadPositions);
