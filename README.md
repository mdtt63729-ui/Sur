<div align="center">

<!-- TODO: banner image goes here once it arrives -->

# Sur

**A modern, local-first music player for Android.**

No account. No tracking. No data collection. Your library stays on your phone.

</div>

---

## About

Sur plays the music you already own — local files, folders and playlists — with a fast,
glass-and-motion interface built on Jetpack Compose. It also pulls in the services you
already use: scrobbling, lyrics, casting and cloud backups.

This is a young project. Expect rough edges, and expect them to get fixed.

## Screenshots

<!-- TODO: screenshots go here once the images arrive -->

| Library | Player | Settings |
|---|---|---|
| _placeholder_ | _placeholder_ | _placeholder_ |

## Features

**Playback**

- Local file playback with gapless transitions, crossfade and a native audio FX stage
- Equalizer, bass boost, virtualizer and reverb, plus AutoEQ import for headphone profiles
- Playback speed and pitch control, sleep timer, and per-song loudness normalisation

**Library**

- Songs, albums, artists, playlists, folders, and a fast search
- Tag editing, sorting and grouping, plus an internal database for large libraries
- Import from Spotify, Apple Music, Navidrome and YouTube Music links

**Interface**

- Material 3 with a glass and motion language, light/dark and AMOLED themes
- Home screen widgets, notification controls, and a floating lyrics pill
- Android Auto, Android TV and desktop builds share the same core

**Extras**

- Synced and word-by-word lyrics, with support for complex scripts
- Scrobbling to Last.fm and Libre.fm, Discord rich presence
- Chromecast and DLNA casting, and a phone-to-TV link
- Cloud backup and restore, and a listen-together session

## Modules

Sur can be extended without rebuilding the app. A module pack (`.surpck`) can add song
sources, lyric providers, metadata providers, audio effects, or a whole custom player
layout — including full interface replacements.

See [`modules/README.md`](modules/README.md) for the pack format and the module API.

## Install

Download the latest APK from the [releases page](https://github.com/mdtt63729-ui/Sur/releases)
and install it. Android 8.0 (API 26) or newer is required.

## Build from source

**Requirements**

- Android Studio (latest stable) — it bundles JDK 21 and the Android SDK
- Android SDK Platform 37, build tools matching `compileSdk`

**Steps**

```bash
git clone https://github.com/mdtt63729-ui/Sur.git
cd Sur
./gradlew assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`. Release builds are minified and
split per ABI; run `./gradlew assembleRelease` for those.

Optional keys (API tokens for translation, AI features and similar) go in
`local.properties` — the app builds and runs without them.

## Contributing

Issues and pull requests are welcome. Keep changes focused, and run
`./gradlew :app:assembleDebug` before opening a pull request.

## License

Sur is free software under the **GNU General Public License v3.0**. See [`LICENSE`](LICENSE)
for the full text. If you distribute a modified version, it must stay under the same
license and keep its copyright notices.

Third-party libraries and their licenses are listed in
[`app/src/main/assets/licenses/third_party_notices.txt`](app/src/main/assets/licenses/third_party_notices.txt).

## Disclaimer

Sur does not host, provide or stream any copyrighted music. It plays files you already
have, and it does not bypass DRM. Some integrations talk to third-party services; using
them means accepting those services' own terms.
