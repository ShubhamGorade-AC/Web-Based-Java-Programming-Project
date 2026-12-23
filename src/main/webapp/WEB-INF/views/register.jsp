<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Women Safety Emergency Alert System | Create account</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body class="auth-page">
	<main class="auth-shell">
		<section class="auth-art">
			<div class="brand brand-light">
				<span class="brand-mark">WS</span><span>Women Safety
					Emergency Alert System</span>
			</div>
			<div class="art-copy">
				<p class="eyebrow">START WITH CONFIDENCE</p>
				<h1>
					Your people.<br>Your journey.<br>Your safety.
				</h1>
				<p>Create an account and add trusted emergency contacts.</p>
			</div>
			<div class="art-foot">A little preparation can make a big
				difference.</div>
		</section>
		<section class="auth-panel">
			<div class="auth-card auth-card-wide">
				<div class="brand">
					<span class="brand-mark">WS</span><span>Women Safety
						Emergency Alert System</span>
				</div>
				<p class="eyebrow">GET STARTED</p>
				<h2>Create your account</h2>
				<p class="muted">A few details to set up your safety profile.</p>
				<form id="registerForm" class="form-stack">
					<label>Full name<input id="regName" required
						maxlength="100" placeholder="Your full name"></label><label>Email
						address<input id="regEmail" type="email" required
						placeholder="you@example.com">
					</label>
					<div class="form-grid">
						<label>Phone number<input id="regPhone" type="tel"
							inputmode="numeric" pattern="[0-9]{10}" maxlength="10" required
							placeholder="10-digit number"></label><label>Password<input
							id="regPassword" type="password" minlength="6" required
							placeholder="At least 6 characters"></label>
					</div>
					<label>Address<textarea id="regAddress" rows="2" required
							placeholder="Your address"></textarea></label>
					<button class="btn btn-primary btn-wide" type="submit">
						Create account <span>→</span>
					</button>
				</form>
				<p id="registerMessage" class="form-message" role="status"></p>
				<p class="auth-switch">
					Already registered? <a href="/login">Sign in</a>
				</p>
			</div>
		</section>
	</main>
	<script src="/js/app.js"></script>
</body>
</html>
