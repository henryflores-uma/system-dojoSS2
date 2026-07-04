// ===== API BASE =====
const API = '/api';

function getToken() { return localStorage.getItem('token'); }
function getUser() { return JSON.parse(localStorage.getItem('user') || 'null'); }
function setSession(data) {
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify({ id: data.id, nombres: data.nombres, apellidos: data.apellidos, email: data.email, rol: data.rol, fotoPerfil: data.fotoPerfil, sedeNombre: data.sedeNombre }));
}
function clearSession() { localStorage.removeItem('token'); localStorage.removeItem('user'); }

function headers(isJson = true) {
    const h = { 'Authorization': 'Bearer ' + getToken() };
    if (isJson) h['Content-Type'] = 'application/json';
    return h;
}

async function apiFetch(url, options = {}) {
    showSpinner();
    try {
        const res = await fetch(API + url, { ...options, headers: options.headers || headers(!(options.body instanceof FormData)) });
        if (res.status === 401) { clearSession(); window.location.href = '/login.html'; return; }
        const data = res.headers.get('content-type')?.includes('json') ? await res.json() : null;
        if (!res.ok) throw new Error(data?.error || 'Error en la solicitud');
        return data;
    } finally {
        hideSpinner();
    }
}

// ===== GUARD =====
function requireAuth(rolesPermitidos = []) {
    const user = getUser();
    if (!user || !getToken()) { window.location.href = '/login.html'; return null; }
    if (rolesPermitidos.length && !rolesPermitidos.includes(user.rol)) {
        window.location.href = '/dashboard.html';
        return null;
    }
    return user;
}

// ===== TOAST =====
function toast(msg, tipo = 'info') {
    let container = document.getElementById('toast-container');
    if (!container) { container = document.createElement('div'); container.id = 'toast-container'; document.body.appendChild(container); }
    const t = document.createElement('div');
    t.className = `toast ${tipo}`;
    t.textContent = msg;
    container.appendChild(t);
    setTimeout(() => { t.style.opacity = '0'; t.style.transform = 'translateX(100%)'; t.style.transition = 'all .3s'; setTimeout(() => t.remove(), 300); }, 3000);
}

// ===== SPINNER =====
function showSpinner() { const s = document.getElementById('spinner'); if (s) s.classList.add('show'); }
function hideSpinner() { const s = document.getElementById('spinner'); if (s) s.classList.remove('show'); }

// ===== MODAL =====
function abrirModal(id) { document.getElementById(id)?.classList.add('open'); }
function cerrarModal(id) { document.getElementById(id)?.classList.remove('open'); }
document.addEventListener('click', e => {
    if (e.target.classList.contains('modal-overlay')) e.target.classList.remove('open');
    if (e.target.classList.contains('modal-close')) e.target.closest('.modal-overlay')?.classList.remove('open');
});

// ===== NAVBAR =====
function inicializarNavbar() {
    const user = getUser();
    if (!user) return;
    const nombreEl = document.getElementById('nav-nombre');
    const fotoEl = document.getElementById('nav-foto');
    const rolEl = document.getElementById('nav-rol');
    if (nombreEl) nombreEl.textContent = user.nombres;
    if (rolEl) {
        const sedePart = (user.rol !== 'DIRECTOR' && user.sedeNombre) ? ' · ' + user.sedeNombre : '';
        rolEl.textContent = user.rol + sedePart;
    }
    if (fotoEl && user.fotoPerfil) fotoEl.src = user.fotoPerfil;

    // Sidebar hamburger
    const ham = document.getElementById('hamburger');
    const sidebar = document.getElementById('sidebar');
    if (ham && sidebar) ham.addEventListener('click', () => sidebar.classList.toggle('open'));

    // Logout
    document.getElementById('btn-logout')?.addEventListener('click', () => { clearSession(); window.location.href = '/login.html'; });

    // Marcar link activo
    const path = window.location.pathname;
    document.querySelectorAll('.nav-link, .sidebar-link').forEach(l => {
        if (l.getAttribute('href') === path) l.classList.add('active');
    });

    // Ocultar links según rol
    ocultarPorRol(user.rol);
}

function ocultarPorRol(rol) {
    document.querySelectorAll('[data-roles]').forEach(el => {
        const roles = el.getAttribute('data-roles').split(',');
        if (!roles.includes(rol)) el.style.display = 'none';
    });
}

// ===== HELPERS =====
const MESES = ['Enero','Febrero','Marzo','Abril','Mayo','Junio','Julio','Agosto','Septiembre','Octubre','Noviembre','Diciembre'];
function nombreMes(n) { return MESES[n - 1] || n; }

function formatMoney(n) { return 'S/ ' + parseFloat(n || 0).toFixed(2); }

function colorCinturon(color) {
    const dark = ['#000000','#8B4513','#8B008B'];
    return dark.includes(color?.toUpperCase()) ? '#FFFFFF' : '#1a1a2e';
}

// ===== FOTO UPLOAD =====
function initFotoUpload(areaId, inputId, previewId) {
    const area = document.getElementById(areaId);
    const input = document.getElementById(inputId);
    const preview = document.getElementById(previewId);
    if (!area || !input) return;
    area.addEventListener('click', () => input.click());
    input.addEventListener('change', () => {
        const file = input.files[0];
        if (file && preview) {
            const reader = new FileReader();
            reader.onload = e => { preview.src = e.target.result; preview.style.display = 'block'; };
            reader.readAsDataURL(file);
        }
    });
}

// ===== MULTIPART FORM DATA =====
function buildFormData(datos, fileInput, fileField = 'foto') {
    const fd = new FormData();
    fd.append('datos', JSON.stringify(datos));
    if (fileInput?.files[0]) fd.append(fileField, fileInput.files[0]);
    return fd;
}

document.addEventListener('DOMContentLoaded', inicializarNavbar);
