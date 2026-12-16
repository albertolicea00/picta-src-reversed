# Security Analysis

**Picta** (`cu.picta.android`) · 2.2.5-beta · version code 50016

This review covers the [decoded manifest](../app/AndroidManifest.xml) and XML resources of the [documented APK](../README.md#target-metadata). Permission declarations alone do not establish runtime grants or data collection.

## Playback, downloads and storage

The manifest declares camera, microphone, media access, broad storage access and package visibility permissions. It assigns media playback to RadioService and data synchronization to DownloadForegroundService. Both services and WebViewActivity declare `exported="false"`. The [file provider configuration](../app/res/xml/file_paths.xml) describes the file locations used for URI sharing.

## Network and backup configuration

The [network configuration](../app/res/xml/network_security_config.xml) permits cleartext in its base rule and repeats that setting for the configured domain. This does not establish which transport the client actually uses. The manifest enables backup. The [backup rules](../app/res/xml/backup_rules.xml) and [data extraction rules](../app/res/xml/data_extraction_rules.xml) list no individual file exclusions.

## Reporting concerns

For issues in the original client, contact the application operator privately. For repository corrections, reference the APK version and file path. Keep credentials, personal data and sensitive technical details out of public issues.
