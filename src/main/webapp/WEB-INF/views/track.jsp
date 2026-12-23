<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Women Safety Emergency Alert System | Shared location</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body class="track-page">
	<main class="track-shell">
		<a class="brand" href="/"><span class="brand-mark">WS</span><span>Women
				Safety Emergency Alert System</span></a>
		<section class="panel track-card">
			<div class="track-icon">⌖</div>
			<p class="eyebrow">SHARED JOURNEY</p>
			<h1>Journey location</h1>
			<p class="muted">This page displays the latest location shared by
				the traveller.</p>
			<div id="trackStatus" class="track-status">Connecting to shared
				location…</div>
			<div class="location-details">
				<div>
					<small>LATITUDE</small><strong id="trackLat">—</strong>
				</div>
				<div>
					<small>LONGITUDE</small><strong id="trackLon">—</strong>
				</div>
				<div>
					<small>LAST UPDATED</small><strong id="trackTime">—</strong>
				</div>
			</div>
			<a id="mapLink" class="btn btn-primary btn-wide disabled-link"
				href="#" target="_blank" rel="noopener">Open in Google Maps ↗</a>
			<p class="track-foot">Location refreshes automatically while
				updates are available.</p>
		</section>
	</main>
	<script src="/js/app.js"></script>
</body>
</html>
