async function logout() {
    try {
        await fetch('/api/v1/auth/logout', {
            method: 'POST'
        });
    } catch (e) {
    }
    window.location.href = '/login';
}

document.getElementById('logoutBtn').addEventListener('click', logout);