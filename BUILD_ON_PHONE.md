# Build Advance FX APK using only your Android phone

This project includes a GitHub Actions workflow that builds a debug APK in the cloud.

## Steps
1. In Chrome, open https://github.com and sign in (or create an account if eligible).
2. Create a new repository named `AdvanceFX-Android`. Keep it private if you prefer.
3. Upload the contents of this ZIP into the repository. Make sure `.github/workflows/build-apk.yml` is included. If the upload screen hides dot-folders, create `.github`, then `workflows`, then `build-apk.yml` using GitHub's web editor.
4. Open the repository's **Actions** tab. If prompted, enable workflows.
5. Choose **Build Advance FX APK** and tap **Run workflow**. Wait for the run to finish successfully.
6. Open the completed run, scroll to **Artifacts**, and download `AdvanceFX-debug-apk`.
7. The artifact is a ZIP. Extract it with your phone's file manager to get `app-debug.apk`.
8. Tap the APK to install. Android may ask you to allow installs from Chrome or your file manager; only enable this for the APK you built from your own repository, then turn it off again.

## Important
- This is a debug APK, not a Play Store release.
- The app currently has a starter editing UI and preset JSON import. Full 3D rendering, true multi-track compositing, and MP4 export are not implemented yet.
- GitHub Actions may require a GitHub account and workflow permissions.
