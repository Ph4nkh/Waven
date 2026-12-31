# Waven

Waven is a mobile music client for Android and iOS built with Kotlin and Compose Multiplatform. Based on SimpMusic by maxrave-dev - https://github.com/maxrave-dev/SimpMusic.

Maintained by [ph4nkh](https://github.com/Ph4nkh). [Releases](https://github.com/Ph4nkh/Waven/releases) ? [Report a bug](https://github.com/Ph4nkh/Waven/issues).

See [branding and compatibility](docs/rebranding.md) for retained identifiers and migration requirements.

## Build and test

Use JDK 21, Python 3 and the Android SDK. Run these commands after cloning or updating the pinned core revision.

```sh
git submodule update --init --recursive
python scripts/prepare-mobile-core.py
./gradlew :androidApp:assembleDebug testAndroidHostTest
```

Use `gradlew.bat` on Windows. For iOS, follow the [Xcode build guide](docs/ios-port.md) on macOS.

## Accounts and support

Open **Settings ? Accounts** to sign in or manage connected services. Last.fm requires a build with credentials.
Use **Help & feedback ? Report a bug** in Settings or the Home profile menu to open [Waven issues](https://github.com/Ph4nkh/Waven/issues).

## Features ✨️
- Play music from YouTube Music or YouTube for free, without ads and in the background
- Available on iOS now (NEW)
- ListenBrainz scrobbling in every build, and scrobbles made offline are sent once you are back online (NEW)
- Skip AI-generated artists in radio (NEW)
- Library sync between your phone and your computer: likes, followed artists, saved albums and podcasts, playlists and listening history
- Radio builder: pick artists, songs and genres and tune one radio from all of them, plus a daily Replay Mix of the songs you play most
- 8D audio that moves the song around your head
- Delete lyrics, and an animated lyrics background that pulses to the beat
- Choose the app icon (Android), search in Settings and a switch to stop long titles scrolling
- Recognize nearby songs, find them in Waven and revisit past matches (Android and iOS)
- Add your own synced lyrics, line by line or word by word, to songs that have none
- Read YouTube comments in Now Playing, and post, reply or like them when signed in
- Four Now Playing styles: Classic, Material 3 Expressive, a redesigned Apple Music player with Apple Music-style lyrics, and SoundCloud
- Ten-band equalizer with custom presets, a curve for each audio output and AutoEq headphone profiles. Effects include delay, reverb, chorus, flanger and crossfeed. On Android, you can also use the system equalizer
- Pick the speaker, headphones or Cast device Waven plays on, without moving other apps' audio
- Waven Wrapped: your year in music, plus monthly recap playlists
- On-device listening analytics: top genres, listening sessions, custom date ranges, a listening clock, a calendar with milestones and a shareable listening receipt
- Word-by-word Apple Music-style lyrics, romanization for up to 20 languages, share lyrics as an image, landscape fullscreen lyrics and a timing offset
- Home screen widgets: turntable, playlists and listening insights
- Preferred audio language for videos with several audio tracks
- High quality up-to 256kbps stream (Opus or AAC) for YouTube Music Premium users
- Browsing Home, Charts, Podcast, Moods & Genre with YouTube Music data at high speed
- Search everything on YouTube
- Spotify Canvas and Animated Album Art supported
- Power your experience with SimpMusic Chart (https://chart.simpmusic.org/)
- Play 1080p video option with subtitle
- Play YouTube Music live stations
- AI song suggestions and an AI reading of your music taste
- Import Spotify and Apple Music playlists from a link, or playlists converted from other apps (NEW)
- Customize your playlist, synced with YouTube Music
- Notifications from followed artists
- Caching and offline playback support, plus Smart downloads of the songs you play most (Android and iOS)
- Play only downloaded music, automatically download new tracks added to downloaded playlists, and pause, resume or retry downloads
- Crossfade with DJ-style like Apple Music
- Customizing THEME (Light, Dark, AMOLED, Color, presets from popular music apps, system font, liquid glass look, etc)
- Reorder lyrics sources and pick a version for each song. Sources include SimpMusic Lyrics, LRCLIB, BetterLyrics, KuGou, NetEase, lrc.red, Spotify (sign-in required) and YouTube transcripts. AI lyrics translation is available in beta (\*)
- Personalize data (\**) and multi-YouTube-account support
- Dislike songs on YouTube Music so it recommends them less
- Last.fm scrobbling (Full version)
- Supports SponsorBlock and Return YouTube Dislike
- Sleep Timer
- Android Auto with online content and voice requests, feature rich UI/UX
- Discord Rich Presence support
- Listen Together: shared rooms that play in sync with friends, joined by QR code or link, compatible with Metrolist
- And many more!

> (\*) Use your own API key from OpenAI, Gemini, OpenRouter, Groq, DeepSeek, Mistral AI, xAI, Together AI, Fireworks AI, Cerebras, Anthropic or any OpenAI-compatible service, or no API key needed with the Kilo provider
> (\**) For users who chose "Send back to Google" feature

> **Warning**
> This app is in the beta stage, so it may have many bugs and make it crash. If you find any bugs,
> please use [Help & feedback](#help--feedback) above.
> Because of depending on YouTube Music, the player error will happen and it's normally, please don't ask me about the stable state of this app.

## Screenshots
 <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/01.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/02.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/03.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/04.png?raw=true" width="200" /> </p> <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/05.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/06.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/07.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/08.png?raw=true" width="200" /> </p> <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/09.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/10.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/11.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/12.png?raw=true" width="200" /> </p> <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/13.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/14.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/15.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/16.png?raw=true" width="200" /> </p> <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/17.png?raw=true" width="200" />
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/18.png?raw=true" width="200" /> </p> <p align="center">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/screenshot/19.png?raw=true" width="800" /> </p>

  #### More [screenshots](https://photos.app.goo.gl/AbieoXG5ctDrpwzp7) here.

## Data
- This app uses hidden API from YouTube Music with some tricks to get data from YouTube Music.
- Use Spotify Web API and some tricks to get Spotify Canvas and Lyrics
- Thanks to [InnerTune](https://github.com/z-huang/InnerTune/) for the idea to get data from YouTube Music. This repo is my inspiration to create this app.
- Special thanks to [SmartTube](https://github.com/yuliskov/SmartTube). This repo help me to extract the streaming URL of YouTube Music.
- Some parts are adapted from [Metrolist](https://github.com/MetrolistGroup/Metrolist), [innertubex](https://github.com/MetrolistGroup/innertubex) and Kyant's [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass); see the header of each file.
- My app is using [SponsorBlock](https://sponsor.ajay.app/) to skip sponsor in YouTube videos.
- ReturnYouTubeDislike for getting information on votes
- Main lyrics data from SimpMusic Lyrics
- Alternative lyrics data from LRCLIB, BetterLyrics, etc
- Song recognition by Shazam.

## Privacy
Waven doesn't have any tracker or third-party server for collecting user data in FOSS version. If YouTube logged-in users enable "Send back to Google" feature, Waven only uses YouTube Music Tracking API to send listening history and listening record of video to Google for better recommendations and supporting artist or YouTube Creator (For API reference, see [this](https://github.com/maxrave-dev/core/blob/master/service/kotlinYtmusicScraper/src/commonMain/kotlin/com/maxrave/kotlinytmusicscraper/Ytmusic.kt)).

The Full version sends usage analytics and crashlytics. You can opt out of usage analytics in Settings (crashlytics is always sent in the Full version).

## Full or FOSS version
Every Android release comes in two builds, `Waven-full-*.apk` and `Waven-foss-*.apk`. The iOS app is the Full build.

| | Full | FOSS |
|---|---|---|
| Crash reports | [Sentry](https://github.com/getsentry/sentry) (open source) | None |
| Usage statistics | Sentry, can be turned off in Settings › About us | None |
| Google Cast | Yes | No (no Google Play Services) |
| Last.fm scrobbling | Yes | No |
| Discord Rich Presence | Log in on Discord's own page | Log in with your Discord account token |

Last.fm and the Discord login need the app's own API keys, which only the official Full build carries. The FOSS build has no keys, no Google Play Services and no tracking. If you want neither crash reports nor usage statistics, use the FOSS version.

## iOS app
- Download `Waven-*-unsigned.ipa` from [Releases](https://github.com/Ph4nkh/Waven/releases). Requires iOS 16 or newer.
- The IPA is not signed: sign and install it with an IPA signer such as Feather or ESign, using your own certificate.

## Translation
[![Crowdin](https://badges.crowdin.net/simpmusic/localized.svg)](https://crowdin.com/project/simpmusic)
<br/>
You can help me translate this app into your language by using Crowdin [Waven on Crowdin](https://crowdin.com/project/simpmusic)
 #### Special thanks to all translators on Crowdin ❤️
 ## FAQ
 #### 1. Wrong Lyrics?
 Lyrics are provided by LRCLIB and other sources. Sometimes lyrics may not match perfectly with the YouTube `videoId` parameter. So I need to use some "String Matcher" and "Duration" to search lyrics. So sometimes, some songs or videos get the wrong lyrics.

#### 2. Why the name or brand is "Waven"?
 Simply, because I love the name. It's a combination of 'Simple' and 'Music'. But Waven is not a simple app, it's all you need for a powerful music streaming app.

#### More FAQ, join [my Discord channel](https://discord.com/channels/1136988323819298856/1349800418745778196)
## Contributing

Contributions are welcome — the full guide lives in [CONTRIBUTING.md](CONTRIBUTING.md). The short version:

1. **Start from an issue.** Every PR needs an accepted issue behind it — open one first so the change is agreed before the code exists.
2. **Fork and branch from `dev`** (`main` tracks releases), and fill in the whole PR template — one checkbox is machine-checked.
3. **AI policy.** AI-*assisted* work is welcome; AI-*driven* work is not:
   - A human must have written or personally reviewed **every line** and be able to answer review comments about it.
   - Unattended agent submissions (Jules, Devin, and friends) are **closed automatically** by the triage bot, on sight.
   - Commits carrying AI co-author trailers (`Co-Authored-By: Claude/Copilot/…`) or "Generated with …" markers are rejected the same way — squash them out first.
   - Repeat offenders are blocked.
4. **Translations** go through [Crowdin](https://crowdin.com/project/simpmusic), never PRs editing the string files directly.

See our [CODE OF CONDUCT](https://github.com/Ph4nkh/Waven/blob/main/CODE_OF_CONDUCT.md). Thanks for all my contributors:

<a href="https://github.com/Ph4nkh/Waven/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=Ph4nkh/Waven" />
</a>

## License
Waven is licensed under [GPL-3.0](LICENSE) with additional terms under section 7:
- Any app that includes Waven code must be open source under GPL-3.0, with its full source code.
- Keep the copyright notices and show "Based on SimpMusic by maxrave-dev" in your app's About or Credits screen.
- Use a different name, application ID and icon; the Waven name and logo are not licensed.
- Do not use Waven code to train AI models.

Violations will be reported, including DMCA takedown notices.

## Legal Disclaimer & Terms of Use

### 1. 100% Free, Open-Source & Strictly Non-Commercial
Waven is a fully open-source project (FOSS) created purely for educational purposes and personal use. **We do not sell this application, nor do we monetize it in any way.** There are no advertisements, no premium features, no subscriptions, and no hidden fees within the app. This project has absolutely no commercial value or financial intent.

### 2. A Custom Browser with Content Filtering
Waven acts strictly as a specialized, third-party web browser and client. It simply parses the publicly available website content and APIs of YouTube and YouTube Music, rendering them in a custom user interface. The ad-free experience it provides is fundamentally no different from using a standard web browser (like Chrome, Firefox, or Brave) equipped with a common ad-blocking extension (such as uBlock Origin).

### 3. Support Content Creators
We deeply respect the hard work of artists, musicians, and content creators. **We strongly encourage all users to subscribe to [YouTube Premium](https://www.youtube.com/premium).** Purchasing a Premium subscription is the best way to financially support the creators you listen to and ensure the continued growth of the platform. Waven is built as a proof-of-concept for developers and enthusiasts, not to harm creators' revenues.

### 4. No Hosting of Copyrighted Material
We do not host, upload, distribute, or store any audio, video, or copyrighted media files on our own servers. All content accessed through this application is stored entirely on Google's/YouTube's servers and remains the property of their respective copyright owners. The app merely acts as a conduit to stream publicly accessible links.

### 5. User Responsibility & Legal Contact
The software is provided "AS IS", without warranty of any kind. The developers of SimpMusic do not encourage or condone piracy. Users are solely responsible for ensuring their usage of this app complies with their local copyright laws and the Terms of Service of the platforms they access.

Because we do not host any media files, we cannot process DMCA takedown requests for audio or video content. However, if you represent a copyright holder or have legal concerns regarding the open-source code itself, please contact us via email at: **ndtminh2608@gmail.com**

  ## Showcase
This project is following clean architecture and MVVM pattern (in UI, app module).

 ### Dependencies graph
  <p float="left">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/dependencies_graph.svg?raw=true" width="800">
 </p>

  ## Support & Donations
 #### Special thanks to all supporter ❤️
 <div align="left">

  ### MOMO or Vietnamese banking
 <p float="left">
 <img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/52770992.jpg?raw=true" width="300">
 </p>

## Waven is sponsored by:
<br />
<a href="https://crowdin.com">
<img src="https://support.crowdin.com/assets/logos/plate/png/crowdin-logo-with-plate.png" width="300"/>
</a>
<br>
<a href="https://sentry.io">
<img src="https://github.com/Ph4nkh/Waven/blob/dev/asset/sentry.svg?raw=true" width="300"/>
</a>
<br>
<br>

Crowdin and Sentry both have a free enterprise plan for Open-source projects. Follow the URLs:
- [Open Source License Request Form | Crowdin](https://crowdin.com/page/open-source-project-setup-request)
- [Sentry for Open Source | Sentry](https://sentry.io/for/open-source/)

## Past sponsored:
<br />
<a href="https://vercel.com/oss">
  <img alt="Vercel OSS Program" src="https://vercel.com/oss/program-badge.svg" />
</a>
<br />
<br />

Check out the Vercel open-source program:
- https://vercel.com/open-source-program

This project is tested with BrowserStack
- Checkout BrowserStack now: https://www.browserstack.com/

*This project is a part of Waven.org Open-source project by me [maxrave-dev](https://github.com/maxrave-dev)*

<!-- GitAds-Verify: 9788276LHF131ESPL12SWLJ8LACOJE89 -->
