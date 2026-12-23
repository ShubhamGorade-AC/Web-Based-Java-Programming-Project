<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Women Safety Emergency Alert System | Dashboard</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body class="app-page">
	<aside class="sidebar">
		<a class="brand brand-side" href="/dashboard"><span
			class="brand-mark">WS</span><span>Women Safety Emergency Alert
				System</span></a>
		<div class="side-label">WORKSPACE</div>
		<a class="side-link active" href="#overview">▦ <span>Overview</span></a><a
			class="side-link" href="#journey">⌖ <span>My journey</span></a><a
			class="side-link" href="#contacts">♡ <span>Emergency
				contacts</span></a><a class="side-link" href="#profile">◉ <span>My
				profile</span></a>
		<div class="sidebar-bottom">
			<div class="safety-note">
				<span>✦</span><strong>Stay safe</strong>
				<p>Keep your emergency contacts up to date.</p>
			</div>
			<button id="logoutBtn" class="side-link side-button">
				↪ <span>Sign out</span>
			</button>
		</div>
	</aside>
	<main class="main-content">
		<header class="topbar">
			<div>
				<p class="eyebrow">PERSONAL SAFETY SPACE</p>
				<h1>
					Good day, <span id="welcomeName">there</span> <span class="wave">✦</span>
				</h1>
				<p class="muted">Your safety dashboard at a glance.</p>
			</div>
			<div class="topbar-right">
				<span class="secure-pill"><i></i> Secure session</span>
				<div class="avatar" id="userInitial">S</div>
			</div>
		</header>
		<section id="overview" class="stats-grid">
			<article class="stat-card">
				<div class="stat-icon lavender">⌖</div>
				<p>Journey status</p>
				<h3 id="journeyStatus">Not started</h3>
				<small id="journeyHint">Start when you're ready</small>
			</article>
			<article class="stat-card">
				<div class="stat-icon peach">♡</div>
				<p>Trusted contacts</p>
				<h3 id="contactCount">0</h3>
				<small>People in your safety circle</small>
			</article>
			<article class="stat-card">
				<div class="stat-icon mint">⌁</div>
				<p>Location sharing</p>
				<h3 id="locationStatus">Off</h3>
				<small>Only while a journey is active</small>
			</article>
		</section>
		<section id="journey" class="panel journey-panel">
			<div class="panel-heading">
				<div>
					<p class="eyebrow">JOURNEY CONTROL</p>
					<h2>Your journey, in control</h2>
					<p class="muted">Start a journey to share location updates with
						your safety circle.</p>
				</div>
				<span class="status-chip" id="journeyChip">● Inactive</span>
			</div>
			<div class="journey-actions">
				<div class="journey-info">
					<div class="journey-symbol">⌖</div>
					<div>
						<strong id="journeyTitle">Ready when you are</strong>
						<p id="journeyDescription">Your location will be shared while
							your journey is active.</p>
					</div>
				</div>
				<div class="button-row">
					<button id="startJourneyBtn" class="btn btn-primary">Start
						journey</button>
					<button id="stopJourneyBtn" class="btn btn-outline" disabled>End
						journey</button>
				</div>
			</div>
			<div id="trackingShare" class="share-box hidden">
				<div>
					<strong>Share your journey link</strong>
					<p class="muted">Anyone with this link can view the latest
						shared location.</p>
					<a id="trackingLink" href="#" target="_blank" rel="noopener">Open
						tracking page</a>
				</div>
				<button id="copyTrackingBtn" class="btn btn-light">Copy
					link</button>
			</div>
			<p id="journeyMessage" class="form-message" role="status"></p>
		</section>
		<section class="sos-panel">
			<div class="sos-copy">
				<p class="eyebrow">NEED HELP?</p>
				<h2>Send an emergency alert</h2>
				<p>Your current location will be included in an email to your
					emergency contacts.</p>
				<small>Use SOS only when you need urgent assistance.</small>
			</div>
			<button id="sosBtn" class="sos-button">
				<span>!</span><strong>SOS</strong><small>Send alert</small>
			</button>
		</section>
		<section class="content-grid">
			<div id="contacts" class="panel">
				<div class="panel-heading">
					<div>
						<p class="eyebrow">YOUR SAFETY CIRCLE</p>
						<h2>Emergency contacts</h2>
						<p class="muted">Add up to three trusted people.</p>
					</div>
					<span class="count-badge" id="contactLimit">0 / 3</span>
				</div>
				<form id="contactForm" class="form-stack compact-form">
					<input id="contactId" type="hidden">
					<div class="form-grid">
						<label>Contact name<input id="contactName" required
							placeholder="Full name"></label><label>Relationship<input
							id="contactRelationship" required placeholder="e.g. Parent"></label>
					</div>
					<div class="form-grid">
						<label>Phone number<input id="contactPhone" type="tel"
							pattern="[0-9]{10}" maxlength="10" required
							placeholder="10-digit number"></label><label>Email
							address<input id="contactEmail" type="email" required
							placeholder="contact@example.com">
						</label>
					</div>
					<div class="button-row">
						<button id="saveContactBtn" class="btn btn-primary" type="submit">Add
							contact</button>
						<button id="cancelEditBtn" class="btn btn-light hidden"
							type="button">Cancel</button>
					</div>
				</form>
				<div id="contactsList" class="contact-list">
					<p class="empty-state">No emergency contacts added yet.</p>
				</div>
				<p id="contactMessage" class="form-message" role="status"></p>
			</div>
			<div id="profile" class="panel">
				<div class="panel-heading">
					<div>
						<p class="eyebrow">YOUR INFORMATION</p>
						<h2>My profile</h2>
						<p class="muted">Keep your details current.</p>
					</div>
				</div>
				<form id="profileForm" class="form-stack compact-form">
					<label>Full name<input id="profileName" required></label><label>Email
						address<input id="profileEmail" type="email" disabled>
					</label><label>Phone number<input id="profilePhone" type="tel"
						pattern="[0-9]{10}" maxlength="10" required></label><label>Address<textarea
							id="profileAddress" rows="3"></textarea></label>
					<button class="btn btn-outline" type="submit">Save changes</button>
				</form>
				<p id="profileMessage" class="form-message" role="status"></p>
			</div>
		</section>
		<footer class="footer-note">
			Women Safety Emergency Alert System · Your safety matters. <span>Location
				access is requested only when you start a journey or send SOS.</span>
		</footer>
	</main>
	<div id="toast" class="toast" role="status"></div>
	<script src="/js/app.js"></script>
</body>
</html>
