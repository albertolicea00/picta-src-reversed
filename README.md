# Picta Source (Reversed)

![Target Version](https://img.shields.io/badge/Target%20Version-2.2.5--beta-blue?style=flat-square)
![Version Code](https://img.shields.io/badge/Version%20Code-50016-informational?style=flat-square)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-orange?style=flat-square)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-green?style=flat-square)
![Last Update](https://img.shields.io/badge/Last%20Update-December%202026-lightgrey?style=flat-square)

<!-- 50 blocks; each full block = 2% (average of TODO tasks and source reconstruction) --> <!-- do not delete this progress-bar-->
<span style="white-space: nowrap;"><code>[████████████████████████████████████████░░░░░░░░░░] 81%</code></span>

**Task-list progress: 9/12 completed (75%); 3 pending. Source reconstruction: 126/142 exact source links (88%).** Tasks have equal weight; overall bar averages task-list progress and exact main-package source links. This is not verified code coverage or a working-app percentage. Run `make progress` or `make inventory` to refresh it from [TODO.md](TODO.md) and `scripts/mapping-stats.sh`.

## Overview

Static analysis of the **Picta** Android client for video, live radio and offline downloads. See [architecture and extraction limits](docs/architecture.md), [class mappings](mappings/classes.json) and [open work](TODO.md).

The application ID is `cu.picta.android`, while the launcher and application classes use `cu.picta.beta`. [PictaApp](src/cu/picta/beta/PictaApp.java) initializes its generated component before registering activity lifecycle callbacks. The manifest separates radio playback and foreground downloads into two services.

See the [security analysis](docs/security.md) for Android permissions, configuration and review limits.

## Target metadata

| Field | Value |
| :--- | :--- |
| APK | `Picta - v2.2.5-beta.apk` |
| Application ID | `cu.picta.android` |
| Version | 2.2.5-beta (50016) |
| Minimum / target SDK | 24 / 36 |
| SHA-256 | `bc3bfa651c239e70a4d05a530c9146e9c03a6d11c1a9c1d8fe761f3bbac82348` |

## Project structure

- [src/](src/) contains raw JADX output for `cu/`. JADX reported 194 errors across the whole APK.
- [app/](app/) contains the decoded [manifest](app/AndroidManifest.xml), selected XML resources and [reviewed Java](app/src/main/java/). Reconstruction is partial and has no standalone Android build.
- Full resources and media stay local. Local inputs live in `.workspace/bin/`, disassembly in `smali/` and ZIP snapshots in `.workspace/archives/`.

## Reproduce and review

Use Python 3.9+, Make, JADX 1.5.6 and Apktool 3.0.3. Place the named APK in `.workspace/bin/`. Run `make verify` to compare its digest with the pinned metadata. Cross-check the package and SDK levels with Android SDK `aapt dump badging ".workspace/bin/Picta - v2.2.5-beta.apk"`.

`make decompile` stages a fresh extraction under `.workspace/` for comparison and populates missing local smali. Inspect jadx.log for incomplete methods. Run `make search-all Q=MainActivity` to search Java and smali, then `make inventory` to refresh the local review queue and progress bar.

## Legal notice

For interoperability research and documentation. Rights to the original application, assets and trademarks remain with their respective owners.

## Related RE Repositories

*Additional explorations, decompilations, and architectural analyses of Cuba's digital app and service ecosystem.*

| Repository | Package | Description |
| :--- | :--- | :--- |
| [transfermovil-src-reversed](https://github.com/albertolicea00/transfermovil-src-reversed) | `cu.etecsa.cubacel.tr.tm` | Reverse-engineered source code, resources, and protocol analysis for ETECSA Transfermóvil (mobile banking, MiTransfer wallet, USSD/SMS, and Boulevard e-commerce). |
| [enzona-src-reversed](https://github.com/albertolicea00/enzona-src-reversed) | `cu.xetid.apk.enzona` | Reverse-engineered source code, resources, and documentation for the XETID ENZONA payment platform and Boulevard / ENZONA-TPV interoperability. |
| [todus-src-reversed](https://github.com/albertolicea00/todus-src-reversed) | `cu.todus.android` | Reverse-engineered source code, resources, and documentation for the toDus instant messaging and collaborative platform. |
| [nauta-src-reversed](https://github.com/albertolicea00/nauta-src-reversed) | `cu.etecsa.enp_oficial` | Reverse-engineered source code, resources, and documentation for the official ETECSA Nauta captive portal and Wi-Fi client. |
| [bancuba-src-reversed](https://github.com/albertolicea00/bancuba-src-reversed) | `cu.bpa.bancuba` | Reverse-engineered source code, resources, and financial calculator analysis for the Banco Popular de Ahorro (BPA) BanCuba client. |
| [apklist-src-reversed](https://github.com/albertolicea00/apklist-src-reversed) | `cu.uci.android.apklis` | Reverse-engineered source code, resources, and documentation for the official Cuban Android app store client (Apklis). |
| [ticket-src-reversed](https://github.com/albertolicea00/ticket-src-reversed) | `cu.xetid.ticket` | Reverse-engineered Android sources, resources and documentation for Ticket (bookings, appointments and queue management). |
| [viajando-src-reversed](https://github.com/albertolicea00/viajando-src-reversed) | `cu.sitrans.viajando` | Reverse-engineered Android sources, resources and documentation for Viajando (passenger transport and travel reservations). |
