# still

Music. Nothing else.

A clean, minimal dark Android music player for the songs already on your phone. No streaming, no accounts, no internet — just your music, a seek bar, and play/pause.

## v0.1

- Song list from your phone's media library
- Play / pause, next / previous
- Seek bar (drag to scrub)
- Shuffle & repeat (off → all → one)
- Mini-player bar at the bottom of the list
- Now-playing screen with artwork tile
- Background playback: music keeps going when the app is closed, with notification / lock-screen controls
- Clean minimal dark UI (near-black, white text, one green accent)

## Install

Grab `ZakPlayer.apk` from the **Releases** tab of this repo, transfer it to your phone, and install. On first launch, grant permission to read your audio files — nothing leaves your phone.

## Build

```bash
# needs Android SDK (platform 35) + JDK 17+
cd app
./gradlew assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

## Permissions

| Permission | Why |
|---|---|
| `READ_MEDIA_AUDIO` | Find the MP3s already on your phone |
| `POST_NOTIFICATIONS` | Show playback controls in the notification |
| `FOREGROUND_SERVICE` + `FOREGROUND_SERVICE_MEDIA_PLAYBACK` | Keep music playing in the background |

Built with Kotlin + Jetpack Compose + Media3 (ExoPlayer).
