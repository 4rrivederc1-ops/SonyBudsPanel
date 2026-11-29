# SonyBudsPanel

A clean-room Android companion project for Sony WF-1000XM5. This repository is independently authored and does not reuse code from other projects.

## Build

On a machine with Android SDK installed:

```bash
gradle assembleDebug
```

GitHub Actions also builds a debug APK on pushes and manual runs. The current UI is a visual prototype; Bluetooth battery acquisition and overlay-trigger behavior still need implementation and device validation. The charging-case percentage is not guaranteed to be available through public Android APIs.
