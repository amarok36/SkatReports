async function readErrorBody(response) {
    try {
        const contentType = response.headers.get('Content-Type') || '';
        if (contentType.includes('application/json')) {
            const body = await response.json();
            if (body && typeof body.error === 'string' && body.error.trim() !== '') {
                return body.error;
            }
        }
    } catch (e) {
    }
    return null;
}

function showError(text) {
    errorMessage.textContent = text;
    errorMessage.classList.add('visible');
}

function hideError() {
    errorMessage.textContent = '';
    errorMessage.classList.remove('visible');
}

function inputNumLat(e) {
    if (!/^[A-Za-z0-9_.@-]$/.test(e.key)
        && !['Backspace','ArrowRight','ArrowLeft','Tab','Enter'].includes(e.key)) {
        e.preventDefault();
    }
}

function inputNumRus(e) {
    if (!/^[А-Яа-яЁё0-9.-]$/.test(e.key)
        && !['Backspace','ArrowRight','ArrowLeft','Tab','Enter'].includes(e.key)) {
        e.preventDefault();
    }
}

function inputRus(e, element) {
    if (e.key === ' ' && element.value.slice(-1) === ' ') {
        e.preventDefault();
    }
    if(!(/^(?:[А-Яа-яЁё\s-]|Backspace|ArrowRight|ArrowLeft|Tab|Enter)$/).test(e.key)) {
        e.preventDefault();
    }
}