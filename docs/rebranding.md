# Waven branding and compatibility

Waven is maintained by ph4nkh, https://github.com/Ph4nkh.
The project, releases and bug reports are hosted at https://github.com/Ph4nkh/Waven.

Based on SimpMusic by maxrave-dev - https://github.com/maxrave-dev/SimpMusic.
Original copyright notices, contributor credits and license files are retained.
The existing icon and logo remain unchanged at the owner's request.

## Installed identity

This update retains com.maxrave.simpmusic (release), com.maxrave.simpmusic.dev
(debug), and the Vivo package com.spotify.music. Kotlin namespaces and the iOS
bundle identifier also remain stable. The proposed com.ph4nkh.waven identifier
is reserved for a separately planned migration.

Changing Android application ID creates a separate installation. Android does
not automatically transfer the old app's private databases, preferences,
tokens, private downloads, background jobs or notification settings. A new
application cannot update the old installation. Existing users would need an
explicit export/import process and potentially renewed provider sign-in.
Signing keys must also remain consistent for updates.

The current rebrand changes display names without changing those identities.
OAuth callbacks, deep-link schemes, database filenames, backup/download
directories, notification channel IDs and protocol keys remain compatible.
Old resource keys and source class names are internal implementation details.
The iOS Xcode target and scheme remain stable for existing build tooling.

## External services

GitHub release checking uses Ph4nkh/Waven. Release assets must be published in
that repository before an update is available. The existing F-Droid channel
and its certificate checks still refer to the upstream package. They are not
a Waven distribution channel and require separate signing/distribution setup
before publishing a Waven release. Sentry configuration likewise belongs to
the existing configured service and requires maintainer-owned credentials
for production distribution.

SimpMusic Lyrics, SimpMusic Charts, import tools, stream configuration,
third-party API addresses and protocol identities retain their upstream names.
Changing them to unprovisioned Waven endpoints would break functionality.
Historical changelogs and source license headers retain original attribution.

## Core module

The core changes are recorded in scripts/mobile-core.patch.
Run python scripts/prepare-mobile-core.py after initializing the pinned
submodule. CI applies the same patch. The script preserves local edits.

## Validation limitations

Android lint reports existing NewApi errors in AutoBackupWorker and UseAppTint errors in widget_preview_playlists.xml. These files were not changed by the rebrand. Kotlin formatting also reports existing long-line and consecutive-comment findings in core source files. iOS compilation requires macOS and Xcode.

## Verified result

Both Android and Vivo debug builds pass. All 295 host tests pass. The signed ARM64 APK was installed as an update on the Z2352N and launched successfully. The About screen displays Waven and ph4nkh with the required upstream attribution. The GitHub latest-release endpoint currently returns 404 because no public release is available.
