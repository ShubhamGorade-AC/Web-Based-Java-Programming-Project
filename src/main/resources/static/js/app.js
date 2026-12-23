(function () {
  'use strict';
  const API = '';
  const TOKEN_KEY = 'safeJourneyToken';
  let activeJourneyId = null;
  let trackingToken = null;
  let locationTimer = null;
  let toastTimer = null;
  const $ = (id) => document.getElementById(id);
  const token = () => sessionStorage.getItem(TOKEN_KEY);
  
  function getContactId(contact) {
      if (!contact || typeof contact !== 'object') return '';

      const raw =
          contact.eid ??
          contact.eId ??
          contact.e_id ??
          contact.id ??
          contact.contactId ??
          '';

      const value = String(raw).trim();

      return (!value || value === 'undefined' || value === 'null')
          ? ''
          : value;
  }
  const params = new URLSearchParams(window.location.search);

  async function request(path, options = {}) {
    const headers = Object.assign({}, options.headers || {});
    if (options.body && !(options.body instanceof FormData)) headers['Content-Type'] = 'application/json';
    if (token()) headers.Authorization = 'Bearer ' + token();
    const response = await fetch(API + path, Object.assign({}, options, { headers }));
    const raw = await response.text();
    let data = raw;
    try { data = raw ? JSON.parse(raw) : null; } catch (_) {}
    if (!response.ok) {
      const message = (data && typeof data === 'object' && (data.message || data.error)) || raw || ('Request failed (' + response.status + ')');
      throw new Error(message);
    }
    return data;
  }
  function showMessage(id, message, error = false) {
    const el = $(id); if (!el) return;
    el.textContent = message || ''; el.classList.toggle('error', !!error);
  }
  function showToast(message) {
    const el = $('toast'); if (!el) return;
    el.textContent = message; el.classList.add('show');
    clearTimeout(toastTimer); toastTimer = setTimeout(() => el.classList.remove('show'), 3000);
  }
  function requireLogin() {
    if (!token()) { window.location.href = '/login'; return false; }
    return true;
  }
  function escapeText(value) { return String(value == null ? '' : value); }

  // Login
  if ($('loginForm')) {
    $('loginForm').addEventListener('submit', async (event) => {
      event.preventDefault(); showMessage('loginMessage', 'Signing in…');
      try {
        const result = await request('/api/auth/login', { method: 'POST', body: JSON.stringify({ email: $('loginEmail').value.trim(), password: $('loginPassword').value }) });
        if (typeof result !== 'string' || !result.trim()) throw new Error('The server did not return a valid JWT token.');
        sessionStorage.setItem(TOKEN_KEY, result.trim().replace(/^"|"$/g, ''));
        window.location.href = '/dashboard';
      } catch (error) { showMessage('loginMessage', error.message, true); }
    });
  }

  // Registration
  if ($('registerForm')) {
    $('registerForm').addEventListener('submit', async (event) => {
      event.preventDefault(); showMessage('registerMessage', 'Creating your account…');
      const phone = $('regPhone').value.trim();
      if (!/^\d{10}$/.test(phone)) return showMessage('registerMessage', 'Enter a valid 10-digit phone number.', true);
      try {
        await request('/api/auth/register', { method: 'POST', body: JSON.stringify({ name: $('regName').value.trim(), email: $('regEmail').value.trim(), password: $('regPassword').value, phonenumber: phone, address: $('regAddress').value.trim() }) });
        showMessage('registerMessage', 'Registration successful. Redirecting to login…');
        setTimeout(() => window.location.href = '/login', 1200);
      } catch (error) { showMessage('registerMessage', error.message, true); }
    });
  }

  // Dashboard
  if ($('startJourneyBtn')) {
    if (!requireLogin()) return;
    $('logoutBtn').addEventListener('click', () => { stopLocationUpdates(); sessionStorage.removeItem(TOKEN_KEY); window.location.href = '/login'; });
    $('startJourneyBtn').addEventListener('click', startJourney);
    $('stopJourneyBtn').addEventListener('click', stopJourney);
    $('sosBtn').addEventListener('click', sendSOS);
    $('contactForm').addEventListener('submit', saveContact);
    $('cancelEditBtn').addEventListener('click', resetContactForm);
    $('profileForm').addEventListener('submit', saveProfile);
    $('copyTrackingBtn').addEventListener('click', async () => {
      const link = $('trackingLink').href;
      try { await navigator.clipboard.writeText(link); showToast('Tracking link copied.'); }
      catch (_) { showToast('Copy is unavailable. Select and copy the link.'); }
    });
    loadDashboard();
  }

  async function loadDashboard() {
    try {
      const user = await request('/user/me');
      $('welcomeName').textContent = user.userName || 'there';
      $('userInitial').textContent = (user.userName || 'S').charAt(0).toUpperCase();
      $('profileName').value = user.userName || '';
      $('profileEmail').value = user.email || '';
      $('profilePhone').value = user.phoneNumber || '';
      $('profileAddress').value = user.address || '';
      await loadContacts();
    } catch (error) {
      showToast(error.message + ' — please sign in again.');
      sessionStorage.removeItem(TOKEN_KEY); setTimeout(() => window.location.href = '/login', 1400);
    }
  }

  
  async function loadContacts() {
      try {
          const contacts = await request('/Emergency/getAll');

          const list = $('contactsList');
          list.replaceChildren();

          const count = Array.isArray(contacts) ? contacts.length : 0;

          $('contactCount').textContent = count;
          $('contactLimit').textContent = count + ' / 3';

          if (count === 0) {
              const empty = document.createElement('p');
              empty.className = 'empty-state';
              empty.textContent = 'No emergency contacts added yet.';
              list.appendChild(empty);
          } else {
              contacts.forEach((contact) => {
                  list.appendChild(contactElement(contact));
              });
          }

          $('saveContactBtn').disabled =
              count >= 3 && !$('contactId').value;

      } catch (error) {
          showMessage('contactMessage', error.message, true);
      }
  }

  function contactElement(contact) {
      const contactId = getContactId(contact);

      const row = document.createElement('div');
      row.className = 'contact-item';

      const avatar = document.createElement('div');
      avatar.className = 'contact-avatar';
      avatar.textContent = (contact.name || '?').charAt(0).toUpperCase();

      const main = document.createElement('div');
      main.className = 'contact-main';

      const name = document.createElement('strong');
      name.textContent = contact.name || 'Contact';

      const detail = document.createElement('small');
      detail.textContent =
          (contact.relationship || '') +
          ' · ' +
          (contact.phoneNumber || '') +
          ' · ' +
          (contact.email || '');

      main.append(name, detail);

      const actions = document.createElement('div');
      actions.className = 'contact-actions';

      const edit = document.createElement('button');
      edit.className = 'mini-btn';
      edit.type = 'button';
      edit.textContent = 'Edit';
      edit.disabled = !contactId;
      edit.addEventListener('click', () => editContact(contact));

      const del = document.createElement('button');
      del.className = 'mini-btn delete';
      del.type = 'button';
      del.textContent = 'Delete';
      del.disabled = !contactId;
      del.addEventListener('click', () => deleteContact(contactId));

      actions.append(edit, del);
      row.append(avatar, main, actions);

      return row;
  }

  function editContact(contact) {
      const contactId = getContactId(contact);

      if (!contactId) {
          return showMessage(
              'contactMessage',
              'Cannot edit: contact ID is missing from server response.',
              true
          );
      }

      $('contactId').value = contactId;
      $('contactName').value = contact.name || '';
      $('contactRelationship').value = contact.relationship || '';
      $('contactPhone').value = contact.phoneNumber || '';
      $('contactEmail').value = contact.email || '';

      $('saveContactBtn').textContent = 'Update contact';
      $('cancelEditBtn').classList.remove('hidden');

      $('contactName').focus();
  }

  function resetContactForm() {
      $('contactForm').reset();
      $('contactId').value = '';

      $('saveContactBtn').textContent = 'Add contact';
      $('cancelEditBtn').classList.add('hidden');
  }

  async function saveContact(event) {
      event.preventDefault();

      const rawId = $('contactId').value.trim();

      const id =
          (!rawId || rawId === 'undefined' || rawId === 'null')
              ? ''
              : rawId;

      const phone = $('contactPhone').value.trim();

      if (!/^\d{10}$/.test(phone)) {
          return showMessage(
              'contactMessage',
              'Enter a valid 10-digit phone number.',
              true
          );
      }

      const body = {
          name: $('contactName').value.trim(),
          relationship: $('contactRelationship').value.trim(),
          phoneNumber: phone,
          email: $('contactEmail').value.trim()
      };

      try {
          await request(
              id
                  ? '/Emergency/update/' + encodeURIComponent(id)
                  : '/Emergency/details',
              {
                  method: id ? 'PUT' : 'POST',
                  body: JSON.stringify(body)
              }
          );

          showMessage(
              'contactMessage',
              id ? 'Contact updated.' : 'Contact added.'
          );

          resetContactForm();
          await loadContacts();

      } catch (error) {
          showMessage('contactMessage', error.message, true);
      }
  }

  async function deleteContact(id) {
      const cleanId =
          id && String(id).trim() !== 'undefined' &&
          String(id).trim() !== 'null'
              ? String(id).trim()
              : '';

      if (!cleanId) {
          return showMessage(
              'contactMessage',
              'Invalid contact ID. Please refresh and try again.',
              true
          );
      }

      if (!window.confirm('Delete this emergency contact?')) {
          return;
      }

      try {
          await request(
              '/Emergency/delete/' + encodeURIComponent(cleanId),
              { method: 'DELETE' }
          );

          showMessage('contactMessage', 'Contact deleted.');
          await loadContacts();

      } catch (error) {
          showMessage('contactMessage', error.message, true);
      }
  }

  
  async function saveProfile(event) {
    event.preventDefault();
    const phone = $('profilePhone').value.trim();
    if (!/^\d{10}$/.test(phone)) return showMessage('profileMessage', 'Enter a valid 10-digit phone number.', true);
    try {
      await request('/user/update', { method: 'PUT', body: JSON.stringify({ userName: $('profileName').value.trim(), phoneNumber: phone, address: $('profileAddress').value.trim() }) });
      $('welcomeName').textContent = $('profileName').value.trim();
      showMessage('profileMessage', 'Profile updated successfully.');
    } catch (error) { showMessage('profileMessage', error.message, true); }
  }
  async function startJourney() {
    if (!navigator.geolocation) return showMessage('journeyMessage', 'Geolocation is not supported by this browser.', true);
    $('startJourneyBtn').disabled = true; showMessage('journeyMessage', 'Starting journey…');
    try {
      const result = await request('/journey/start', { method: 'POST' });
      activeJourneyId = result.id; trackingToken = result.trackingToken;
      $('journeyStatus').textContent = 'Active'; $('journeyHint').textContent = 'Location updates enabled';
      $('locationStatus').textContent = 'On'; $('journeyChip').textContent = '● Active'; $('journeyChip').classList.add('live');
      $('journeyTitle').textContent = 'Your journey is active'; $('journeyDescription').textContent = 'Your browser will share location updates while this page is open.';
      $('startJourneyBtn').disabled = true; $('stopJourneyBtn').disabled = false;
      const link = window.location.origin + '/track/' + encodeURIComponent(trackingToken);
      $('trackingLink').href = link; $('trackingLink').textContent = link; $('trackingShare').classList.remove('hidden');
      showMessage('journeyMessage', 'Journey started. Allow location access when your browser asks.');
      sendCurrentLocation(); locationTimer = setInterval(sendCurrentLocation, 30000);
    } catch (error) { $('startJourneyBtn').disabled = false; showMessage('journeyMessage', error.message, true); }
  }
  function sendCurrentLocation() {
    if (!activeJourneyId || !navigator.geolocation) return;
    navigator.geolocation.getCurrentPosition(async (position) => {
      try {
        await request('/location/save', { method: 'POST', body: JSON.stringify({ journeyId: activeJourneyId, latitude: position.coords.latitude, longitude: position.coords.longitude }) });
        showMessage('journeyMessage', 'Location updated at ' + new Date().toLocaleTimeString() + '.');
      } catch (error) { showMessage('journeyMessage', 'Location save failed: ' + error.message, true); }
    }, (error) => showMessage('journeyMessage', 'Location permission/error: ' + error.message, true), { enableHighAccuracy: true, timeout: 15000, maximumAge: 5000 });
  }
  function stopLocationUpdates() { if (locationTimer) clearInterval(locationTimer); locationTimer = null; }
  async function stopJourney() {
    if (!activeJourneyId) return;
    $('stopJourneyBtn').disabled = true;
    try {
      await request('/journey/stop/' + encodeURIComponent(activeJourneyId), { method: 'POST' });
      stopLocationUpdates(); activeJourneyId = null;
      $('journeyStatus').textContent = 'Completed'; $('journeyHint').textContent = 'Journey ended'; $('locationStatus').textContent = 'Off';
      $('journeyChip').textContent = '● Completed'; $('journeyChip').classList.remove('live');
      $('journeyTitle').textContent = 'Journey completed'; $('journeyDescription').textContent = 'Location updates have stopped.';
      $('startJourneyBtn').disabled = false; showMessage('journeyMessage', 'Journey ended successfully.');
    } catch (error) { $('stopJourneyBtn').disabled = false; showMessage('journeyMessage', error.message, true); }
  }
  function sendSOS() {
    if (!navigator.geolocation) return showToast('This browser does not support location sharing.');
    if (!window.confirm('Send an SOS alert with your current location to your emergency contacts?')) return;
    $('sosBtn').disabled = true; showToast('Getting your current location…');
    navigator.geolocation.getCurrentPosition(async (position) => {
      try {
        const lat = position.coords.latitude, lon = position.coords.longitude;
        const result = await request('/alert/sos?lat=' + encodeURIComponent(lat) + '&lon=' + encodeURIComponent(lon), { method: 'POST' });
        showToast(typeof result === 'string' ? result : 'SOS request sent.');
      } catch (error) { showToast('SOS failed: ' + error.message); }
      finally { $('sosBtn').disabled = false; }
    }, (error) => { showToast('Could not get location: ' + error.message); $('sosBtn').disabled = false; }, { enableHighAccuracy: true, timeout: 15000 });
  }

  // Public tracking page: token is in /track/{token}.
  if ($('trackStatus')) {
    const tokenValue = window.location.pathname.split('/').filter(Boolean).pop();
    async function refreshPublicLocation() {
      try {
        const location = await request('/public/track/' + encodeURIComponent(tokenValue));
        const lat = location.latitude, lon = location.longitude;
        $('trackLat').textContent = escapeText(lat); $('trackLon').textContent = escapeText(lon);
        $('trackTime').textContent = location.recordedAt ? new Date(location.recordedAt).toLocaleString() : 'Available';
        $('mapLink').href = 'https://www.google.com/maps?q=' + encodeURIComponent(lat + ',' + lon);
        $('mapLink').classList.remove('disabled-link'); $('trackStatus').textContent = 'Latest shared location received';
      } catch (error) { $('trackStatus').textContent = error.message || 'No location is available yet.'; }
    }
    refreshPublicLocation(); setInterval(refreshPublicLocation, 10000);
  }
})();
