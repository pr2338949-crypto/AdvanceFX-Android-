# Advance FX Android — Starter Project

This is the first native Android project foundation for Advance FX.

## Included in this starter
- Native Android app using Kotlin + Jetpack Compose
- Dark cinematic editor interface
- Media picker for video, image and audio files
- Editable title layer with Chrome, Gold, Glass and Neon preview styles
- Scale control and Glow / Blur / Vignette toggles
- Basic timeline-track layout

## Not implemented yet
- True extruded 3D geometry and bevel renderer
- Real multi-layer video compositing and audio mixing
- Keyframes / graph editor / speed ramp
- MP4 export and GPU rendering

The export button is deliberately marked as not ready. It does not create a fake export.

## Build an APK
1. Install Android Studio on a computer.
2. Open this `AdvanceFX_Android` folder.
3. Let Gradle sync complete.
4. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Android Studio will show the generated APK location.

Requires Android Studio with Android SDK 35 and internet access for first Gradle dependency sync.

## Preset import (new in this update)

The editor now has an **Import Preset** button. It reads Advance FX `.afxpreset` / JSON files and applies title text, material, scale, glow, blur and vignette settings.

A sample is included at `Sample_Presets/Chrome_Cinematic_Title.afxpreset`.

### Compatibility note
After Effects, Node Video, Alight Motion and Nova Editor use different project/preset formats, and some are proprietary or version-specific. This build does **not** directly parse their native project files. The import button currently supports the documented Advance FX JSON preset format. Format-specific converters can be added when sample files and their permitted format specifications are available.
