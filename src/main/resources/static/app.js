(() => {
    // State
    let gameId = crypto.randomUUID();
    let board = [[0, 0, 0], [0, 0, 0], [0, 0, 0]];
    let currentPlayer = 1; // 1 = X (user), 2 = O (computer)
    let busy = false;
    let ended = false;

    const boardEl = document.getElementById('board');
    const statusEl = document.getElementById('status');
    const newBtn = document.getElementById('newGameBtn');

    function symbol(v) {
        return v === 1 ? 'X' : v === 2 ? 'O' : ''
    }

    function render() {
        boardEl.innerHTML = '';
        for (let r = 0; r < 3; r++) {
            for (let c = 0; c < 3; c++) {
                const v = board[r][c];
                const btn = document.createElement('button');
                btn.className = 'cell' + ((busy || ended) ? ' disabled' : '');
                if (v === 1) btn.classList.add('x');
                else if (v === 2) btn.classList.add('o');
                btn.setAttribute('role', 'gridcell');
                btn.setAttribute('aria-label', `Клетка ${r + 1}:${c + 1}`);
                btn.textContent = symbol(v);
                if (!busy && !ended && board[r][c] === 0) {
                    btn.addEventListener('click', () => onUserClick(r, c));
                } else {
                    btn.disabled = true;
                }
                boardEl.appendChild(btn);
            }
        }
    }

    function setStatus(text, isError = false) {
        statusEl.textContent = text;
        statusEl.classList.toggle('error', isError);
    }

    function isGameOver(b) {
        const lines = [
            // rows
            [b[0][0], b[0][1], b[0][2]], [b[1][0], b[1][1], b[1][2]], [b[2][0], b[2][1], b[2][2]],
            // cols
            [b[0][0], b[1][0], b[2][0]], [b[0][1], b[1][1], b[2][1]], [b[0][2], b[1][2], b[2][2]],
            // diags
            [b[0][0], b[1][1], b[2][2]], [b[0][2], b[1][1], b[2][0]],
        ];
        for (const line of lines) {
            if (line[0] !== 0 && line[0] === line[1] && line[1] === line[2]) return line[0];
        }
        // draw?
        const anyEmpty = b.some(row => row.some(v => v === 0));
        return anyEmpty ? 0 : -1; // -1 draw
    }

    async function onUserClick(r, c) {
        if (busy || board[r][c] !== 0) return;
        // optimistic update (required by server: exactly one new 1)
        const nextBoard = board.map(row => row.slice());
        nextBoard[r][c] = 1;

        await sendMove({id: gameId, board: {cells: nextBoard}, currentPlayer: 2});
    }

    async function sendMove(payload) {
        busy = true;
        render();
        setStatus('Ход компьютера…');
        try {
            const res = await fetch(`/game/${gameId}`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(payload)
            });
            const text = await res.text();
            if (!res.ok) {
                setStatus(text || 'Ошибка запроса', true);
                busy = false;
                render();
                return;
            }
            const data = JSON.parse(text);
            board = data.board.cells;
            currentPlayer = data.currentPlayer;
            const result = isGameOver(board);
            if (result === 1) {
                setStatus('Вы выиграли!');
                ended = true;
            } else if (result === 2) {
                setStatus('Компьютер выиграл.');
                ended = true;
            } else if (result === -1) {
                setStatus('Ничья.');
                ended = true;
            } else {
                setStatus('Ваш ход');
                ended = false;
            }
        } catch (e) {
            setStatus('Сеть недоступна или сервер не запущен', true);
        } finally {
            busy = false;
            render();
        }
    }

    function newGame() {
        gameId = crypto.randomUUID();
        board = [[0, 0, 0], [0, 0, 0], [0, 0, 0]];
        currentPlayer = 1;
        ended = false;
        setStatus('Новая игра. Ваш ход');
        render();
    }

    newBtn.addEventListener('click', newGame);
    render();
})();
