# Waven

Waven is a mobile music player for Android and iOS, built with Kotlin and Compose Multiplatform.

## What it does

Stream and organize music from YouTube Music, manage a personal library, and listen with synchronized lyrics and background playback.

## Features

- Music playback, queues, playlists, albums, artists, and radio
- Search, downloads, and offline playback
- Synchronized lyrics and playback customization
- YouTube, Spotify, and Discord account integrations
- ListenBrainz, Libre.fm, teal.fm, and Last.fm scrobbling where configured
- Android widgets, Android Auto, and music recognition

## Platforms

- Android 8.0 and later
- iOS, built with Xcode on macOS

## Install and build

Install a published Android APK from the [Waven releases](https://github.com/Ph4nkh/Waven/releases) page. iOS builds require the project and Xcode on macOS.

To build Android from source, initialize the pinned core module and run:

```sh
git submodule update --init --recursive
python scripts/prepare-mobile-core.py
./gradlew :androidApp:assembleDebug
```

On Windows, use `gradlew.bat` in place of `./gradlew`.
