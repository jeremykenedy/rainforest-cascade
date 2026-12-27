<p align="center">
  <a href="https://github.com/jeremykenedy/rainforest-cascade#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.67fbb8f08d94.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.6a7db98249f1.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.27f8b3a886d6.svg"><img src="art/banner-light.a87203b87841.svg#gh-light-mode-only" alt="Rainforest Cascade" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/rainforest-cascade#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.d5171576048d.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.254bae11ffa8.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.442a0ba1f7b1.svg"><img src="art/banner-dark.06a203cdc11a.svg#gh-dark-mode-only" alt="Rainforest Cascade" width="800"></picture></a>
</p>

<p align="center">A moving 3D waterfall, forest and pool with adjustable flow, mist and lighting.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
    <a href="https://github.com/jeremykenedy/rainforest-cascade/releases"><img src="https://img.shields.io/github/downloads/jeremykenedy/rainforest-cascade/total" alt="GitHub release downloads"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/releases"><img src="https://img.shields.io/github/v/release/jeremykenedy/rainforest-cascade?label=latest%20release" alt="Latest release"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/ci.yml/badge.svg" alt="Build, tests, and coverage"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/style.yml"><img src="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/style.yml/badge.svg" alt="Code style"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/docs.yml"><img src="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/docs.yml/badge.svg" alt="Documentation checks"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/security.yml"><img src="https://github.com/jeremykenedy/rainforest-cascade/actions/workflows/security.yml/badge.svg" alt="Privacy checks"></a>
    <a href="https://img.shields.io/github/license/jeremykenedy/rainforest-cascade"><img src="https://img.shields.io/github/license/jeremykenedy/rainforest-cascade?label=license" alt="Apache 2.0 license"></a>
</p>

<p align="center">
    <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow&style=social" alt="Follow jeremykenedy on GitHub"></a>
    <a href="https://github.com/jeremykenedy/rainforest-cascade/stargazers"><img src="https://img.shields.io/badge/Star-this%20repo-yellow?logo=github&style=social" alt="Star this repository"></a>
    <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-jeremykenedy-ea4aaa?logo=githubsponsors&logoColor=white" alt="Sponsor"></a>
</p>

## Table of Contents

- [Privacy](#privacy)
- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Configuration](#configuration)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Screenshots](#screenshots)
- [Building and testing](#building-and-testing)
- [Documentation](#documentation)
- [Changelog](#changelog)
- [License](#license)

## Privacy

The app has no ads, analytics, telemetry, diagnostics, crash reporting, or tracking. It requests no network permission and makes no network requests. Settings remain on the device. The optional command-line installer contacts GitHub only when you explicitly ask it to download a release; it sends no TV or usage data.

## Features

| Feature | What it does | Guide |
| --- | --- | --- |
| Live waterfall | Flowing water, rock cliffs, a reflective pool and impact mist. | [Architecture](docs/ARCHITECTURE.md) |
| Water formation | Choose a curtain, split falls or terraces, then set width, speed and foam. | [Configuration](docs/CONFIGURATION.md) |
| Surroundings | Forest, mossy stone, canyon and garden choices with day or night lighting. | [Configuration](docs/CONFIGURATION.md) |
| Appearance and motion | Set haze, brightness, camera movement, water ripples and the requested frame rate. | [Configuration](docs/CONFIGURATION.md) |
| Optional clock | Show local time over the moving scene. | [Configuration](docs/CONFIGURATION.md) |
| TV integration | DreamService, native preview and a local settings provider. | [Installation](docs/INSTALLATION.md) |

## Requirements

Android API 23 or newer and OpenGL ES 2.0 are required. The project targets API 36. The display supplies the render surface. See [verification](docs/VERIFICATION.md) for tested behavior and performance limits.

Current native and physical results are distinguished in [device verification](docs/VERIFICATION.md). Automatic idle activation across vendor configurations and sustained thermal/power behavior remain unverified.

## Installation

Connect the TV to ADB and run the guided installer. It downloads the latest stable release, verifies the published SHA-256 checksum, and installs or updates the app.

```bash
python3 install.py --serial TV_IP:5555
```

Install a locally built APK with `python3 install.py --serial TV_IP:5555 --apk build/rainforest-cascade.apk`. To remove the app and its settings, run `python3 install.py --serial TV_IP:5555 --uninstall`. Unattended removal requires `--uninstall --yes --force`. The installer does not change the TV's screensaver selection, timers, sleep behavior, or system update settings. Select Rainforest Cascade in the device's screensaver settings after installation.

## Configuration

Open Rainforest Cascade from the TV launcher to update settings. Changes apply the next time the screensaver starts. For supported options, defaults, and the host settings-provider schema, see [configuration](docs/CONFIGURATION.md).

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided installation and TV setup:

```bash
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
firetv-screensavers --install=rainforest-cascade
screensaver --set=rainforest-cascade
firetv-screensavers --uninstall=rainforest-cascade --force
```

Repeat the install command to update the existing package. This downloads the latest stable published release. Toolkit also manages supported launcher choices, sleep/screensaver timers and settings safeguards. Visual choices live in this app. Fire TV UI discovers installed dreams and provides its documented preview and settings integration.

## Screenshots

[See the scene and settings](docs/SCREENSHOTS.md), captured from the Android TV build.

![Rainforest Cascade running in native Android TV Preview](art/screenshots/scene-1.2.0-api34.png)

## Building and testing

Use Android SDK platform 36 and build-tools 36.0.0. The first build creates a unique signing key in `~/.android/`; keep it secure and back it up for future signed updates.

```bash
bash build.sh
bash test.sh
bash scripts/test-python-coverage.sh
bash scripts/test-coverage.sh
python3 scripts/check-docs.py
python3 scripts/check-privacy.py
bash scripts/check-style.sh
```

The Java coverage gate is 100% line and branch coverage for the project-owned settings and option-resolution logic. Android framework, decoder, graphics and lifecycle code require native verification and are outside host JaCoCo coverage. The Python installer is gated at 100% line and branch coverage.

## Documentation

[Current native screenshots](docs/SCREENSHOTS.md) | [1.2.0 release notes](docs/releases/v1.2.0.md)

- [Original sunrise garden, rendering and limits](docs/GARDEN.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Building](docs/BUILDING.md)
- [CI](docs/CI.md)
- [Configuration](docs/CONFIGURATION.md)
- [Media provenance and licenses](docs/MEDIA.md)
- [Quality correction and verification boundaries](docs/QUALITY-AUDIT.md)
- [Installation](docs/INSTALLATION.md)
- [Developer integration contract](docs/INTEGRATION.md)
- [Releasing](docs/RELEASING.md)
- [Testing](docs/TESTING.md)
- [Troubleshooting](docs/TROUBLESHOOTING.md)
- [Verification and device results](docs/VERIFICATION.md)
- [Version 1.0.0 release notes](docs/releases/v1.0.0.md)

See [1.1.0 upgrade and release details](docs/releases/v1.1.0.md).

## Changelog

See the [changelog](CHANGELOG.md) for the release history.

## License

Rainforest Cascade is licensed under the [Apache License, Version 2.0](LICENSE). Recorded clips have their own Creative Commons licenses. See [NOTICE](NOTICE) and [media provenance](docs/MEDIA.md) for authors, licenses and modifications. Credits and the full application license are also available offline from settings.
