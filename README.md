# LocalSeva Android
Upload all files including .github/workflows/build.yml to a new GitHub repository. Open Actions > Build LocalSeva APK > Run workflow (or wait for push build). Download LocalSeva-APK artifact and extract LocalSeva.apk. This is a debug-signed WebView app, not a Play Store release. Payment, camera capture and OTP flows require device testing; file picker is implemented. No backend changes. Debug signing keys can differ between builds; uninstalling may be necessary for subsequent installs. For production use a persistent release signing key.

## Animated startup
Native offline handshake animation overlays the existing WebView on a fresh activity launch. The website loads underneath. The overlay fades out after page completion and a minimum 2.6 seconds, or after an 8-second fallback so slow networks cannot trap the user. Existing app ID, icon, URL and file picker are unchanged. Build using the existing GitHub Actions workflow. Android SDK/device testing is required to verify the animation and website behavior.

Splash: bundled photorealistic clasp image, CSS fade/scale and branding animation. No external network required for splash. The hands are a single joined pose, not articulated motion.
