// ─── STATE ───
let selectedSeats = [], selectedMovie = null, selectedTime = null;
let cartItems = [], bookedSeats = {}, currentUser = null;
let starRating = 0, promoDiscount = 0;

// ─── BOOKING ───
function confirmBooking() {
    if (!selectedSeats.length) return;
    promoDiscount = 0;
    const price = selectedMovie ? selectedMovie.price : 75000;
    const total = selectedSeats.length * price;
    document.getElementById('confirmDetails').innerHTML = `
        <b>🎬 ${selectedMovie ? selectedMovie.title : 'Phim'}</b><br>
        🕐 ${selectedTime}<br>
        💺 Ghế: <b style="color:var(--gold)">${selectedSeats.join(', ')}</b><br>
        🎟️ ${selectedSeats.length} vé × ${price.toLocaleString()} ₫
    `;
    document.getElementById('promoCodeInput').value = '';
    document.getElementById('promoMsg').textContent = '';
    document.getElementById('finalTotal').textContent = total.toLocaleString('vi-VN') + ' ₫';
    openModal('confirmModal');
}

function applyPromo() {
    const code = document.getElementById('promoCodeInput').value.trim().toUpperCase();
    const pct = VALID_PROMOS[code];
    const price = selectedMovie ? selectedMovie.price : 75000;
    const base = selectedSeats.length * price;
    if (pct) {
        promoDiscount = pct;
        const disc = Math.round(base * pct / 100);
        const final = base - disc;
        document.getElementById('promoMsg').innerHTML = `<span style="color:var(--green)">✓ Giảm ${pct}% – tiết kiệm ${disc.toLocaleString()} ₫!</span>`;
        document.getElementById('finalTotal').textContent = final.toLocaleString('vi-VN') + ' ₫';
    } else {
        promoDiscount = 0;
        document.getElementById('promoMsg').innerHTML = `<span style="color:var(--red)">✗ Mã không hợp lệ</span>`;
        document.getElementById('finalTotal').textContent = base.toLocaleString('vi-VN') + ' ₫';
    }
}

function finalConfirm() {
    const name = document.getElementById('custName').value.trim() || 'Khách hàng';
    const phone = document.getElementById('custPhone').value.trim();
    if (!phone) {
        showNotif('⚠️ Vui lòng nhập số điện thoại!', 'error');
        return;
    }
    closeModal('confirmModal');
    if (selectedTime && selectedMovie) {
        if (!bookedSeats[selectedTime]) bookedSeats[selectedTime] = [];
        bookedSeats[selectedTime].push(...selectedSeats);
        const price = selectedMovie.price;
        const base = selectedSeats.length * price;
        const final = promoDiscount ? Math.round(base * (1 - promoDiscount / 100)) : base;
        cartItems.push({
            movie: selectedMovie.title,
            time: selectedTime,
            seats: [...selectedSeats],
            name,
            price: final,
            emoji: selectedMovie.emoji
        });
        updateCartCount();
        updateCartUI();
    }
    selectedSeats = [];
    renderSeatMap();
    updateSummary();
    showNotif('🎉 Đặt vé thành công!');
}

function updateCartCount() {
    const n = cartItems.length;
    document.getElementById('cartBadge').style.display = n ? 'flex' : 'none';
    document.getElementById('cartBadge').textContent = n;
    document.getElementById('mnavBadge').style.display = n ? 'inline' : 'none';
    document.getElementById('mnavBadge').textContent = n;
}

function updateCartUI() {
    const empty = '<p style="color:var(--text3);text-align:center;padding:30px">Chưa có vé nào được đặt.</p>';
    const html = cartItems.length ? cartItems.map((c, i) => `
        <div style="background:var(--surface2);border-radius:9px;padding:13px;margin-bottom:10px;border:1px solid var(--border)">
            <div style="display:flex;align-items:center;gap:10px;margin-bottom:6px">
                <span style="font-size:24px">${c.emoji}</span>
                <div>
                    <div style="font-weight:600;color:var(--gold)">${c.movie}</div>
                    <div style="font-size:11px;color:var(--text3)">${c.name}</div>
                </div>
                <button onclick="cancelTicket(${i})" style="margin-left:auto;background:none;border:1px solid var(--border);color:var(--text3);border-radius:5px;padding:3px 8px;cursor:pointer;font-size:11px" title="Hủy vé">✕</button>
            </div>
            <div style="font-size:12px;color:var(--text2)">⏰ ${c.time}</div>
            <div style="font-size:12px;color:var(--text2)">💺 ${c.seats.join(', ')}</div>
            <div style="font-size:12px;color:var(--gold);margin-top:4px;font-weight:600">💰 ${c.price.toLocaleString('vi-VN')} ₫</div>
        </div>
    `).join('') : empty;
    ['cartListModal', 'cartListMain'].forEach(id => {
        const el = document.getElementById(id);
        if (el) el.innerHTML = html || empty;
    });
}

function cancelTicket(idx) {
    cartItems.splice(idx, 1);
    updateCartCount();
    updateCartUI();
    showNotif('🗑️ Đã hủy vé');
}

// ─── LOGIN ───
function openLoginModal() {
    document.getElementById('loginModal').classList.add('open');
}

function closeLoginModal() {
    document.getElementById('loginModal').classList.remove('open');
}

function switchLoginTab(el, formId) {
    document.querySelectorAll('.login-tab').forEach(t => t.classList.remove('active'));
    el.classList.add('active');
    document.querySelectorAll('.login-form-section').forEach(s => s.classList.remove('active'));
    document.getElementById(formId).classList.add('active');
}

function switchLoginTabById(formId) {
    document.querySelectorAll('.login-tab').forEach((t, i) => {
        t.classList.toggle('active', i === (formId === 'login-form' ? 0 : 1));
    });
    document.querySelectorAll('.login-form-section').forEach(s => s.classList.remove('active'));
    document.getElementById(formId).classList.add('active');
}

function doLogin() {
    const email = document.getElementById('loginEmail').value.trim();
    const pass = document.getElementById('loginPass').value;
    if (!email || !pass) {
        showNotif('⚠️ Vui lòng điền đủ thông tin!', 'error');
        return;
    }
    const name = email.split('@')[0];
    setLoggedIn(name);
    closeLoginModal();
    showNotif(`👋 Chào mừng trở lại, ${name}!`);
}

function doRegister() {
    const name = document.getElementById('regName').value.trim();
    const email = document.getElementById('regEmail').value.trim();
    const phone = document.getElementById('regPhone').value.trim();
    const pass = document.getElementById('regPass').value;
    if (!name || !email || !phone || !pass) {
        showNotif('⚠️ Vui lòng điền đủ thông tin!', 'error');
        return;
    }
    if (pass.length < 8) {
        showNotif('⚠️ Mật khẩu phải ít nhất 8 ký tự!', 'error');
        return;
    }
    setLoggedIn(name);
    closeLoginModal();
    showNotif(`🎉 Đăng ký thành công! Chào ${name}!`);
}

function socialLogin(provider) {
    setLoggedIn('Người dùng ' + provider);
    closeLoginModal();
    showNotif(`✓ Đăng nhập ${provider} thành công!`);
}

function setLoggedIn(name) {
    currentUser = name;
    const initials = name.split(' ').map(w => w[0]).join('').slice(0, 2).toUpperCase();
    document.getElementById('loginArea').innerHTML = `
        <div class="user-menu" onclick="openModal('profileModal')">
            <div class="user-avatar">${initials}</div>
            <span style="font-size:13px;color:var(--text2);display:none" class="user-name">${name}</span>
        </div>
    `;
}

function sendForgot() {
    const email = document.getElementById('forgotEmail').value;
    if (!email) {
        showNotif('⚠️ Nhập email của bạn!', 'error');
        return;
    }
    closeModal('forgotModal');
    showNotif('📧 Đã gửi liên kết đặt lại mật khẩu!');
}

// ─── PASSWORD STRENGTH ───
function checkPassStrength(input, prefix) {
    const val = input.value;
    let score = 0;
    if (val.length >= 8) score++;
    if (/[A-Z]/.test(val)) score++;
    if (/[0-9!@#$%]/.test(val)) score++;
    if (prefix === 'reg') {
        const bars = ['sb1', 'sb2', 'sb3'];
        const cls = ['weak', 'ok', 'strong'];
        bars.forEach((id, i) => {
            const el = document.getElementById(id);
            if (el) {
                el.className = 'strength-bar ' + (i < score ? cls[Math.min(score - 1, 2)] : '');
            }
        });
    }
}

// ─── REVIEW ───
function setStars(n) {
    starRating = n;
    document.querySelectorAll('#starRating .star').forEach((s, i) => {
        s.classList.toggle('active', i < n);
    });
}

function submitReview() {
    if (!starRating) {
        showNotif('⭐ Hãy chọn số sao!', 'error');
        return;
    }
    const movie = document.getElementById('reviewMovie').value;
    const textarea = document.querySelector('#tab-promo textarea');
    const text = textarea ? textarea.value.trim() : '';
    if (!text) {
        showNotif('✍️ Hãy viết nhận xét!', 'error');
        return;
    }
    const reviews = window.REVIEWS = window.REVIEWS || [];
    reviews.unshift({ movie, stars: starRating, text, name: currentUser || 'Ẩn danh', time: 'Vừa xong' });
    starRating = 0;
    document.querySelectorAll('#starRating .star').forEach(s => s.classList.remove('active'));
    if (textarea) textarea.value = '';
    renderReviews();
    showNotif('⭐ Cảm ơn bạn đã đánh giá!');
}

function renderReviews() {
    const reviews = window.REVIEWS || [];
    const el = document.getElementById('reviewList');
    if (!reviews.length) {
        el.innerHTML = '';
        return;
    }
    el.innerHTML = '<div style="font-size:13px;font-weight:600;color:var(--text2);margin-bottom:10px">Đánh giá gần đây:</div>' +
        reviews.slice(0, 3).map(r => `
            <div style="background:var(--surface3);border-radius:8px;padding:12px;margin-bottom:8px">
                <div style="display:flex;justify-content:space-between;margin-bottom:5px">
                    <span style="font-size:12px;font-weight:600">${r.name} – ${r.movie}</span>
                    <span style="color:var(--gold);font-size:13px">${'★'.repeat(r.stars)}${'☆'.repeat(5 - r.stars)}</span>
                </div>
                <div style="font-size:12px;color:var(--text2)">${r.text}</div>
                <div style="font-size:10px;color:var(--text3);margin-top:5px">${r.time}</div>
            </div>
        `).join('');
}

// ─── MODALS ───
function openModal(id) {
    document.getElementById(id)?.classList.add('open');
}

function closeModal(id) {
    document.getElementById(id)?.classList.remove('open');
}

// Close modals when clicking outside
document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.modal-bg').forEach(m => {
        m.addEventListener('click', function(e) {
            if (e.target === this) this.classList.remove('open');
        });
    });
    document.getElementById('loginModal').addEventListener('click', function(e) {
        if (e.target === this) closeLoginModal();
    });
});
