// ─── NAVIGATION ───
function setNav(el, tab) {
    document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));
    el.classList.add('active');
    setTabById(tab);
}

function setTab(el, tab) {
    document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
    el.classList.add('active');
    setTabById(tab);
}

function mobileNav(el, tab) {
    document.querySelectorAll('.mnav-btn').forEach(b => b.classList.remove('active'));
    el.classList.add('active');
    if (tab === 'cart') {
        openModal('cartModal');
        return;
    }
    setTabById(tab);
    window.scrollTo({ top: 0, behavior: 'smooth' });
}

function setTabById(tab) {
    ['now', 'soon', 'early', 'showtimes', 'promo', 'cart'].forEach(t => {
        const el = document.getElementById('tab-' + t);
        if (el) el.style.display = t === tab ? 'block' : 'none';
    });
}

// ─── RENDER MOVIES ───
function renderMovies(movies, containerId) {
    const g = document.getElementById(containerId);
    if (!g) return;
    g.innerHTML = movies.map((m, idx) => `
        <div class="movie-card" onclick="selectMovie(${idx},'${containerId}')">
            <div class="movie-poster">
                <div class="poster-bg">${m.emoji}</div>
                <div class="poster-overlay"></div>
                <span class="movie-badge badge-${m.badge}">${m.badge === 'now' ? 'Đang chiếu' : m.badge === 'early' ? 'Chiếu sớm' : 'Sắp chiếu'}</span>
                <span class="movie-rating">⭐ ${m.rating}</span>
                <button class="like-btn ${m.liked ? 'liked' : ''}" onclick="toggleLike(event,${idx},'${containerId}')" title="${m.liked ? 'Bỏ yêu thích' : 'Yêu thích'}">${m.liked ? '❤️' : '🤍'}</button>
            </div>
            <div class="movie-info">
                <div class="movie-title">${m.title}</div>
                <div class="movie-genre">${m.genre}</div>
                <div class="movie-meta">
                    <span class="movie-dur">🕐 ${m.dur}</span>
                    <button class="book-btn" onclick="event.stopPropagation();selectMovieAndGo(${containerId === 'nowGrid' ? 'MOVIES_NOW' : 'MOVIES_EARLY'}[${idx}])">Đặt vé</button>
                </div>
            </div>
        </div>
    `).join('');
}

function toggleLike(ev, idx, containerId) {
    ev.stopPropagation();
    const arr = containerId === 'nowGrid' ? MOVIES_NOW : MOVIES_EARLY;
    arr[idx].liked = !arr[idx].liked;
    renderMovies(arr, containerId);
    showNotif(arr[idx].liked ? '❤️ Đã thêm vào yêu thích!' : 'Đã bỏ yêu thích');
}

function selectMovie(idx, containerId) {
    const arr = containerId === 'nowGrid' ? MOVIES_NOW : MOVIES_EARLY;
    const m = arr[idx];
    openMovieDetail(m);
}

function openMovieDetail(m) {
    selectMovieAndGo(m);
}

function renderSoon() {
    document.getElementById('soonBody').innerHTML = MOVIES_SOON.map((m, i) => `
        <tr>
            <td><strong>${m.title}</strong></td>
            <td><span class="genre-pill">${m.genre.split('/')[0].trim()}</span></td>
            <td class="release-date">📅 ${m.date}</td>
            <td class="hide-sm">${m.dur}</td>
            <td style="min-width:100px">
                <div class="progress-bar"><div class="progress-fill" style="width:${m.interest}%"></div></div>
                <div class="interest-label">${m.interest}% quan tâm</div>
            </td>
            <td><button class="remind-btn" onclick="toggleRemind(this,'${m.title}')">🔔 Nhắc</button></td>
        </tr>
    `).join('');
}

function toggleRemind(btn, title) {
    btn.classList.toggle('reminded');
    if (btn.classList.contains('reminded')) {
        btn.textContent = '✓ Nhắc';
        showNotif('🔔 Sẽ nhắc bạn khi phim chiếu!');
    } else {
        btn.innerHTML = '🔔 Nhắc';
    }
}

function renderPromos() {
    document.getElementById('promoGrid').innerHTML = PROMOS.map(p => `
        <div class="promo-card ${p.color}" onclick="copyPromo('${p.code}')">
            <div class="promo-icon">${p.icon}</div>
            <div class="promo-title">${p.title}</div>
            <div class="promo-desc">${p.desc}</div>
            <div class="promo-code">${p.code}</div>
        </div>
    `).join('');
}

function copyPromo(code) {
    navigator.clipboard?.writeText(code).catch(() => {});
    showNotif(`✂️ Đã copy mã: ${code}`);
}

// ─── DATES ───
function renderDates() {
    const days = ['CN', 'T2', 'T3', 'T4', 'T5', 'T6', 'T7'];
    const today = new Date();
    let html = '';
    for (let i = 0; i < 7; i++) {
        const d = new Date(today);
        d.setDate(today.getDate() + i);
        html += `<button class="date-btn ${i === 0 ? 'active' : ''}" onclick="selectDate(this)">
            <div class="day">${i === 0 ? 'Hôm nay' : days[d.getDay()]}</div>
            <div class="num">${d.getDate()}</div>
        </button>`;
    }
    document.getElementById('dateSelector').innerHTML = html;
}

function selectDate(btn) {
    document.querySelectorAll('.date-btn').forEach(b => b.classList.remove('active'));
    btn.classList.add('active');
    renderShowtimes();
}

// ─── SHOWTIME ───
function renderShowtimes() {
    if (!selectedMovie) return;
    document.getElementById('cinemaShowtimes').innerHTML = CINEMAS.map(c => `
        <div class="cinema-block">
            <div class="cinema-name">
                <div class="cinema-name-left">${c.name}</div>
                <span class="cinema-dist">📍 ${c.dist}</span>
            </div>
            <div class="times-row">
                ${c.times.map(t => {
                    const almostFull = t.avail <= 10;
                    const status = almostFull ? `<div class="seats" style="color:var(--red-light)">⚠️ Còn ${t.avail}!</div>` :
                        t.avail <= 30 ? `<div class="seats" style="color:var(--gold)">Còn ${t.avail}</div>` :
                            `<div class="seats">Còn ${t.avail}/${t.seats}</div>`;
                    return `<div class="time-slot ${almostFull ? 'almost-full' : ''}" onclick="selectTime(this,'${t.t}','${c.name}')">
                        <div class="time">${t.t}</div>
                        ${status}
                        <div class="lang">${t.lang}</div>
                    </div>`;
                }).join('')}
            </div>
        </div>
    `).join('');
}

function selectMovieAndGo(m) {
    selectedMovie = m;
    selectedSeats = [];
    document.getElementById('stPoster').textContent = m.emoji;
    document.getElementById('stTitle').textContent = m.title;
    document.getElementById('stMeta').textContent = `⏱️ ${m.dur}  ·  ⭐ ${m.rating || '—'}  ·  ${m.price ? m.price.toLocaleString() + ' ₫/vé' : ''}`;
    document.getElementById('stTags').innerHTML = m.genre.split('/').map(g => `<span class="tag">${g.trim()}</span>`).join('');
    document.getElementById('seatSection').style.display = 'none';
    renderShowtimes();
    setTabById('showtimes');
    document.querySelectorAll('.tab').forEach((t, i) => {
        if (i === 3) t.classList.add('active');
        else t.classList.remove('active');
    });
    document.querySelectorAll('.mnav-btn').forEach((b, i) => {
        if (i === 2) b.classList.add('active');
        else b.classList.remove('active');
    });
    window.scrollTo({ top: 0, behavior: 'smooth' });
}

function selectTime(el, time, cinema) {
    document.querySelectorAll('.time-slot').forEach(t => t.classList.remove('selected'));
    el.classList.add('selected');
    selectedTime = `${time} – ${cinema}`;
    selectedSeats = [];
    renderSeatMap();
    document.getElementById('seatSection').style.display = 'block';
    document.getElementById('seatMovieTitle').textContent = selectedMovie ? ' · ' + selectedMovie.title : '';
    updateSummary();
    setTimeout(() => document.getElementById('seatSection').scrollIntoView({ behavior: 'smooth', block: 'start' }), 150);
}

// ─── SEAT MAP ───
function renderSeatMap() {
    const key = selectedTime || '';
    if (!bookedSeats[key]) bookedSeats[key] = [];
    const fixedBooked = SEAT_LAYOUT.flatMap(r => r.booked.map(n => r.row + n));
    const allBooked = [...new Set([...fixedBooked, ...bookedSeats[key]])];
    document.getElementById('seatGrid').innerHTML = SEAT_LAYOUT.map(r => {
        let row = `<div class="seat-row"><span class="row-label">${r.row}</span>`;
        for (let i = 1; i <= r.count; i++) {
            const id = r.row + i;
            const isVip = r.vip.includes(i);
            const isBooked = allBooked.includes(id);
            const isSel = selectedSeats.includes(id);
            let cls = isBooked ? 'booked' : isSel ? 'selected' : isVip ? 'vip' : 'avail';
            row += `<button class="seat ${cls}" id="seat-${id}" ${isBooked ? 'disabled' : ''} onclick="toggleSeat('${id}',${isVip})">${i}</button>`;
            if (i === Math.floor(r.count / 2) && r.count >= 8) row += '<div class="seat-gap"></div>';
        }
        return row + '</div>';
    }).join('');
}

function toggleSeat(id, isVip) {
    const idx = selectedSeats.indexOf(id);
    if (idx >= 0) {
        selectedSeats.splice(idx, 1);
    } else if (selectedSeats.length < 8) {
        selectedSeats.push(id);
    } else {
        showToast('⚠️ Tối đa 8 ghế mỗi lần đặt');
        return;
    }
    document.querySelectorAll('[id^="seat-"]').forEach(el => {
        const sid = el.id.replace('seat-', '');
        if (el.disabled) return;
        const row = SEAT_LAYOUT.find(r => r.row === sid[0]);
        const isV = row && row.vip.includes(parseInt(sid.slice(1)));
        el.className = 'seat ' + (selectedSeats.includes(sid) ? 'selected' : isV ? 'vip' : 'avail');
    });
    updateSummary();
}

function updateSummary() {
    const price = selectedMovie ? selectedMovie.price : 75000;
    const total = selectedSeats.length * price;
    document.getElementById('sumMovie').textContent = selectedMovie ? selectedMovie.title : '—';
    document.getElementById('sumTime').textContent = selectedTime || '—';
    document.getElementById('sumSeats').textContent = selectedSeats.length ? selectedSeats.join(', ') : '—';
    document.getElementById('sumCount').textContent = selectedSeats.length;
    document.getElementById('sumTotal').textContent = total.toLocaleString('vi-VN') + ' ₫';
    document.getElementById('confirmBtn').disabled = selectedSeats.length === 0;
}

// ─── SEARCH ───
function handleSearch() {
    const q = document.getElementById('searchInput').value.toLowerCase().trim();
    const genre = document.getElementById('genreFilter').value;
    const filtered = MOVIES_NOW.filter(m => {
        const matchQ = !q || m.title.toLowerCase().includes(q) || m.genre.toLowerCase().includes(q);
        const matchG = !genre || m.genre.includes(genre);
        return matchQ && matchG;
    });
    renderFilteredMovies(filtered, 'nowGrid');
    document.getElementById('nowCount').textContent = filtered.length + ' phim';
}

function renderFilteredMovies(movies, containerId) {
    const g = document.getElementById(containerId);
    if (!g) return;
    if (!movies.length) {
        g.innerHTML = '<p style="color:var(--text3);grid-column:1/-1;padding:30px;text-align:center">Không tìm thấy phim phù hợp.</p>';
        return;
    }
    renderMoviesArr(movies, containerId);
}

function renderMoviesArr(movies, containerId) {
    const allMovies = containerId === 'nowGrid' ? MOVIES_NOW : MOVIES_EARLY;
    const g = document.getElementById(containerId);
    g.innerHTML = movies.map((m) => {
        const idx = allMovies.indexOf(m);
        return `
            <div class="movie-card" onclick="openMovieDetail(MOVIES_NOW[${idx}]||MOVIES_EARLY[${idx - MOVIES_NOW.length}]||MOVIES_NOW[0])">
                <div class="movie-poster">
                    <div class="poster-bg">${m.emoji}</div>
                    <div class="poster-overlay"></div>
                    <span class="movie-badge badge-${m.badge}">${m.badge === 'now' ? 'Đang chiếu' : m.badge === 'early' ? 'Chiếu sớm' : 'Sắp chiếu'}</span>
                    <span class="movie-rating">⭐ ${m.rating}</span>
                    <button class="like-btn ${m.liked ? 'liked' : ''}" onclick="event.stopPropagation();toggleLikeByRef(event,${allMovies.indexOf(m)},'${containerId}')">${m.liked ? '❤️' : '🤍'}</button>
                </div>
                <div class="movie-info">
                    <div class="movie-title">${m.title}</div>
                    <div class="movie-genre">${m.genre}</div>
                    <div class="movie-meta">
                        <span class="movie-dur">🕐 ${m.dur}</span>
                        <button class="book-btn" onclick="event.stopPropagation();selectMovieAndGo(${JSON.stringify(m).replace(/"/g, "'")})" >Đặt vé</button>
                    </div>
                </div>
            </div>`;
    }).join('');
}

function toggleLikeByRef(ev, idx, containerId) {
    ev.stopPropagation();
    const arr = containerId === 'nowGrid' ? MOVIES_NOW : MOVIES_EARLY;
    arr[idx].liked = !arr[idx].liked;
    renderMovies(arr, containerId);
    showNotif(arr[idx].liked ? '❤️ Đã thêm vào yêu thích!' : 'Đã bỏ yêu thích');
}

// ─── NOTIFICATIONS ───
function showNotif(msg, type = '') {
    const n = document.getElementById('notif');
    n.textContent = msg;
    n.className = 'notif show ' + (type === 'error' ? 'error' : '');
    setTimeout(() => n.classList.remove('show'), 3200);
}

function showToast(msg) {
    const stack = document.getElementById('toastStack');
    const t = document.createElement('div');
    t.className = 'toast';
    t.textContent = msg;
    stack.appendChild(t);
    requestAnimationFrame(() => t.classList.add('show'));
    setTimeout(() => {
        t.classList.remove('show');
        setTimeout(() => t.remove(), 400);
    }, 2800);
}

// ─── INIT ───
function init() {
    renderMovies(MOVIES_NOW, 'nowGrid');
    renderMovies(MOVIES_EARLY, 'earlyGrid');
    renderSoon();
    renderDates();
    renderPromos();
    updateCartUI();
}

// Initialize when DOM is ready
document.addEventListener('DOMContentLoaded', init);
