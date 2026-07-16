:root {
  /* ---- Color tokens: "Meridian" hotel identity ---- */
  --ink: #0F2A26;          /* deep teal-black, primary dark surface */
  --ink-soft: #163A34;     /* slightly lighter teal, card surfaces on dark */
  --marble: #EFEAE1;       /* warm marble white, primary light surface */
  --marble-dim: #E3DCCF;   /* deeper marble for borders/dividers */
  --brass: #B08D57;        /* brass accent - CTAs, highlights */
  --brass-bright: #C9A46E;
  --wine: #6E2A35;         /* deep wine - status/alerts, secondary accent */
  --sage: #7C9A82;         /* muted sage - success/available */
  --charcoal: #201E19;     /* primary text on light */
  --charcoal-soft: #55524A;/* secondary text on light */

  /* type */
  --font-display: 'Fraunces', Georgia, serif;
  --font-body: 'Work Sans', -apple-system, sans-serif;
  --font-mono: 'IBM Plex Mono', monospace;

  --radius-sm: 4px;
  --radius-md: 8px;
  --shadow-card: 0 12px 32px -16px rgba(15, 42, 38, 0.35);
}

* { box-sizing: border-box; }

html, body {
  margin: 0;
  padding: 0;
  background: var(--marble);
  color: var(--charcoal);
  font-family: var(--font-body);
  -webkit-font-smoothing: antialiased;
}

#root { min-height: 100vh; display: flex; flex-direction: column; }

h1, h2, h3, h4 {
  font-family: var(--font-display);
  font-weight: 600;
  margin: 0 0 0.5em;
  letter-spacing: -0.01em;
  color: var(--ink);
}

a { color: inherit; text-decoration: none; }

button {
  font-family: var(--font-body);
  cursor: pointer;
  border: none;
}

button:focus-visible,
a:focus-visible,
input:focus-visible,
select:focus-visible,
textarea:focus-visible {
  outline: 2px solid var(--brass);
  outline-offset: 2px;
}

input, select, textarea {
  font-family: var(--font-body);
  font-size: 15px;
}

@media (prefers-reduced-motion: reduce) {
  * { animation: none !important; transition: none !important; }
}

.container {
  max-width: 1180px;
  margin: 0 auto;
  padding: 0 32px;
}

/* ---- shared building blocks ---- */

.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 13px 26px;
  border-radius: var(--radius-sm);
  font-size: 14px;
  font-weight: 600;
  letter-spacing: 0.02em;
  text-transform: uppercase;
  transition: transform 0.15s ease, box-shadow 0.15s ease, background 0.15s ease;
}
.btn-primary {
  background: var(--brass);
  color: var(--ink);
}
.btn-primary:hover { background: var(--brass-bright); transform: translateY(-1px); }
.btn-primary:disabled { opacity: 0.5; cursor: not-allowed; transform: none; }

.btn-ghost {
  background: transparent;
  color: var(--marble);
  border: 1px solid rgba(239, 234, 225, 0.4);
}
.btn-ghost:hover { border-color: var(--marble); }

.btn-dark {
  background: var(--ink);
  color: var(--marble);
}
.btn-dark:hover { background: var(--ink-soft); }

.btn-danger {
  background: transparent;
  color: var(--wine);
  border: 1px solid var(--wine);
}
.btn-danger:hover { background: var(--wine); color: var(--marble); }

.eyebrow {
  font-family: var(--font-mono);
  font-size: 12px;
  letter-spacing: 0.12em;
  text-transform: uppercase;
  color: var(--brass);
}

.card {
  background: #fff;
  border: 1px solid var(--marble-dim);
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-card);
}

.field {
  display: flex;
  flex-direction: column;
  gap: 6px;
  margin-bottom: 18px;
}
.field label {
  font-size: 13px;
  font-weight: 600;
  color: var(--charcoal-soft);
}
.field input, .field select, .field textarea {
  padding: 11px 14px;
  border: 1px solid var(--marble-dim);
  border-radius: var(--radius-sm);
  background: #fff;
  color: var(--charcoal);
}

.status-pill {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 100px;
  font-size: 11px;
  font-weight: 600;
  letter-spacing: 0.04em;
  text-transform: uppercase;
  font-family: var(--font-mono);
}
.status-PENDING { background: #F1E5CC; color: #8A6A1E; }
.status-CONFIRMED { background: #DCE8DD; color: #3E6B47; }
.status-CANCELLED { background: #F1DCDF; color: var(--wine); }
.status-COMPLETED { background: #DCE3E8; color: #2E4A5A; }
.status-SUCCESS { background: #DCE8DD; color: #3E6B47; }
.status-NOT_PAID { background: #F1E5CC; color: #8A6A1E; }

.error-text { color: var(--wine); font-size: 13px; margin-top: 4px; }
.helper-text { color: var(--charcoal-soft); font-size: 13px; }

.page-loading, .page-empty {
  padding: 80px 20px;
  text-align: center;
  color: var(--charcoal-soft);
}
