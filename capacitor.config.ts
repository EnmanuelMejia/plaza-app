import type { CapacitorConfig } from '@capacitor/cli';

// Plaza de la Luna — personal companion app for the property owner.
// NOT a product: no sales, no rental/booking features, no marketing surface.
// Private distribution only (Play internal track / Apple TestFlight).
// Branding is Plaza's own (3D moon-badge logo, site theme #0C3B3C).
// Interstitium Labs branding/funnels appear ONLY in the site footer
// (owner order 2026-10-26 19:47 — footer-only rule), which the live-URL
// shell inherits from plazadelaluna.com; nothing IL-branded above it.
const config: CapacitorConfig = {
  appId: 'dev.plazadelaluna.app',
  appName: 'Plaza de la Luna',
  webDir: 'www',
  // Live-URL shell mode: the app loads the owner's Plaza site from its
  // canonical host. The bundled www/ shell is the offline/boot fallback.
  server: {
    url: 'https://plazadelaluna.com',
    cleartext: false,
    androidScheme: 'https',
    allowNavigation: ['plazadelaluna.com', '*.plazadelaluna.com'],
  },
  ios: {
    // 'always' keeps the WebView sized for the notch/home-indicator insets.
    contentInset: 'always',
    // Navigation stays inside the Plaza domains; anything else opens the browser.
    limitsNavigationsToAppBoundDomains: true,
  },
};

export default config;
