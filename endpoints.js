export default function Footer() {
  return (
    <footer style={styles.footer}>
      <div className="container" style={styles.inner}>
        <div>
          <div style={styles.brand}>Meridian</div>
          <p style={styles.tagline}>Considered rooms, quietly excellent service.</p>
        </div>
        <div style={styles.meta}>
          <span>© {new Date().getFullYear()} Meridian Hotel</span>
          <span>Built with Spring Boot · React · MySQL</span>
        </div>
      </div>
    </footer>
  );
}

const styles = {
  footer: {
    background: 'var(--ink)',
    marginTop: 'auto',
    padding: '40px 0',
  },
  inner: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    flexWrap: 'wrap',
    gap: 16,
  },
  brand: {
    fontFamily: 'var(--font-display)',
    fontSize: 20,
    color: 'var(--marble)',
  },
  tagline: {
    color: 'rgba(239,234,225,0.6)',
    fontSize: 13,
    margin: '4px 0 0',
  },
  meta: {
    display: 'flex',
    flexDirection: 'column',
    alignItems: 'flex-end',
    gap: 4,
    color: 'rgba(239,234,225,0.5)',
    fontSize: 12,
    fontFamily: 'var(--font-mono)',
  },
};
