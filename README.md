# Mondoyot Scan for Android

Scan paper documents with the phone camera, make them searchable and tidy them up, all on the phone.
Formerly CLIO Scan (`app.cliopdf.scan`); Mondoyot Scan is a separate app (`app.mondoyot.scan`).

## Features
- **Scan** with automatic edge detection, cropping and clean-up (Google ML Kit document scanner), any number of pages
- **Searchable PDFs**: on-device text recognition adds an invisible text layer (works offline, model bundled)
- **Photos → PDF**, **Import PDF**, **Merge**, **Compress** (3 levels), **Copy text**
- **Organize pages**: reorder, rotate, delete, save or save as copy
- **Send to Mac** (built, currently hidden): see `Features.MAC_LINK`. Mondoyot PDF does not have the receiving
  side yet; the phone half is kept so it can be switched on once it does.
- Share to any app, save to device, "Share to Mondoyot Scan" from other apps
- Private by design: no account, no analytics, documents kept in app storage and excluded from cloud backup

## Building
Every push to `main` builds a signed APK with GitHub Actions (**Actions › Build APK › Artifacts**).
Other branches can be built from **Actions › Build APK › Run workflow**.
Pushing a tag such as `v1.0.0` also attaches the APK to a GitHub Release.

Local build: Android Studio (Koala or newer) or `gradle assembleRelease` with JDK 17 and Gradle 8.10.

### Signing key
The release key is **not** in this repository. CI reads it from the repository secrets
`MONDOYOT_KEYSTORE_B64` (base64 of the PKCS#12 file), `MONDOYOT_KEYSTORE_PASSWORD`, `MONDOYOT_KEY_ALIAS` and
`MONDOYOT_KEY_PASSWORD`; builds of `main` fail without them. Keep an offline backup of the key file and its
password — Android refuses updates signed with a different key.

The old CLIO Scan key that used to live in `signing/` was published with this repository and must not be used again.

## Requirements
Android 8.0 or newer with Google Play services (used by the document and QR scanners; the scanner module is
downloaded once by Play services).

## Protocol (phone → Mac, kept from CLIO PDF; not active)
`POST http://<mac>:<port>/v1/hello|upload`, headers `X-Clio-Pairing: <pid>`, `X-Clio-Nonce: <base64 12 bytes>`.
Body = AES-256-GCM(key from QR, nonce, AAD = pid) of `[u32 BE header length][JSON header][file bytes]`.
QR: `clio-pdf://pair?v=1&id=<macId>&n=<name>&p=<port>&h=<ip,…>&k=<base64url key>&pid=<pid>`.
Bonjour service `_cliopdf._tcp` with TXT `id=<macId>`.

## Licenses
PDFBox-Android (Apache 2.0), Lucide icons (ISC), AndroidX/Compose (Apache 2.0), ML Kit (Google APIs Terms).
