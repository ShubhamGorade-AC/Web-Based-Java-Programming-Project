<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Women Safety Emergency Alert System | Login</title>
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
				<p class="eyebrow">YOUR SAFETY, OUR PRIORITY</p>
				<h1>
					Every journey<br>deserves peace<br>of mind.
				</h1>
				<p>Stay connected with the people who care about you.</p>
			</div>
			<div class="art-foot">Travel confidently. Stay connected.</div>
		</section>
		<section class="auth-panel">
			<div class="auth-card">
				<div class="brand">
					<span class="brand-mark">WS</span><span>Women Safety
						Emergency Alert System</span>
				</div>
				<p class="eyebrow">WELCOME BACK</p>
				<h2>Sign in to your account</h2>
				<p class="muted">Enter your details to continue.</p>
				<form id="loginForm" class="form-stack">
					<label>Email address<input id="loginEmail" type="email"
						autocomplete="email" required placeholder="you@example.com"></label><label>Password<input
						id="loginPassword" type="password" autocomplete="current-password"
						required placeholder="Enter your password"></label>
					<button class="btn btn-primary btn-wide" type="submit">
						Sign in <span>→</span>
					</button>
				</form>
				<p id="loginMessage" class="form-message" role="status"></p>
				<p class="auth-switch">
					New to Women Safety Emergency Alert System? <a href="/register">Create
						an account</a>
				</p>
			</div>
		</section>
	</main>
	<script src="/js/app.js"></script>
</body>
</html>
