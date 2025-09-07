(() => {
    function qs(sel){return document.querySelector(sel);}
    const form = qs('form[data-auth]');
    if(!form) return;

    const mode = form.getAttribute('data-auth'); // 'login' | 'register'
    const statusEl = qs('#authStatus');

    function setStatus(msg, err=false){
        if(!statusEl) return;
        statusEl.textContent = msg;
        statusEl.classList.toggle('error', err);
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        const login = qs('#login').value.trim();
        const password = qs('#password').value.trim();
        if(login.length < 3 || password.length < 3){
            setStatus('Минимум 3 символа в каждом поле', true);
            return;
        }
        setStatus('Отправка...');
        try {
            if(mode === 'register') {
                const res = await fetch('/register', {
                    method: 'POST',
                    headers: {'Content-Type': 'application/json'},
                    body: JSON.stringify({login, password})
                });
                const text = await res.text();
                if(!res.ok){
                    setStatus(text || 'Ошибка регистрации', true);
                    return;
                }
                // после успешной регистрации сразу авторизуемся
                await doAuthorize(login, password, false);
            } else {
                await doAuthorize(login, password, true);
            }
        } catch (e) {
            setStatus('Сеть недоступна или сервер не запущен', true);
        }
    });

    async function doAuthorize(login, password, clearStatus){
        if(clearStatus) setStatus('Авторизация...');
        const base64Credentials = btoa(`${login}:${password}`);
        const res = await fetch('/authorize', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({base64Credentials})
        });
        const text = await res.text();
        if(!res.ok){
            setStatus(text || 'Ошибка авторизации', true);
            return;
        }
        try { localStorage.setItem('userId', JSON.parse(text)); } catch (_) {}
        setStatus('Успех! Переходим...');
        location.href = '/';
    }
})();

