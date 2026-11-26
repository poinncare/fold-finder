<p align="center">
  <img src="docs/images/finder-tahoe.png" width="112" alt="Fold Finder icon based on the macOS Finder icon" />
</p>

<h1 align="center">Fold Finder for Android Foldables, Tablets, and Large Screens</h1>

<p align="center">
  <b>A touch-first file manager for Android foldables, tablets, and large screens.</b><br>
  Use compact touch controls while folded, then unfold into tabs, Miller columns, dual-pane browsing, network and cloud storage, and full keyboard &amp; mouse navigation.
</p>

<p align="center">
  <a href="https://github.com/poinncare/fold-finder/releases/latest"><b>⬇ Download FoldFinder.apk</b></a>
  &nbsp;·&nbsp; <a href="#what-it-is">Features</a>
  &nbsp;·&nbsp; <a href="#phone-and-cloud">Phone &amp; Cloud</a>
  &nbsp;·&nbsp; <a href="#made-for-foldables">Foldable Design</a>
  &nbsp;·&nbsp; <a href="#limitations">Limitations</a>
  &nbsp;·&nbsp; <a href="#install">Install</a>
  &nbsp;·&nbsp; <a href="#privacy">Privacy</a>
  &nbsp;·&nbsp; <a href="#how-its-built">Architecture</a>
  &nbsp;·&nbsp; <a href="#licenses">Licenses</a>
</p>

<p align="center">
</p>

<p align="center">
  <sub>A personal passion project, developed and tested on ChromeOS hardware.<br>
  Not affiliated with or endorsed by Google or any employer (<a href="#about-this-project">more</a>).</sub>
</p>

<p align="center">
  <img src="docs/images/mock_1_main.jpg" width="900" alt="Fold Finder main window in light theme showing browser-style tabs in the title bar, tree navigation, and details file view" />
  <br>
  <sub>Browser-style tabs live right inside the desktop caption bar with no wasted vertical space.</sub>
</p>

---

## What it is

**Fold Finder** brings the file management experience of macOS Finder and Windows File Explorer to Android foldables, tablets, and laptops. The layout adapts from compact touch controls on a folded phone to a multi-pane workspace when unfolded. Its primary focus is Android foldables; Chromebook and other large-screen Android compatibility is a secondary benefit.

* **Tabs directly in the title bar:** Drawn straight into Android 15's desktop caption bar alongside window controls. Open new tabs (`Ctrl+T`), close (`Ctrl+W`), switch (`Ctrl+Tab` or `Alt+1…9`), duplicate, reopen recently closed tabs, or tear off into independent desktop windows (`Ctrl+N`).
* **Four versatile view modes + clean Recents:**
  * **Details View (`Ctrl+1`):** Resizable, sortable columns for Name, Date modified, Type, Size, POSIX permissions, and Color tags.
  * **Grid View (`Ctrl+2`):** Rich thumbnail previews with smooth trackpad zoom (`Ctrl+=` / `Ctrl+-` / `Ctrl+0`), including images and videos on SMB / NAS shares, WebDAV, FTP, and mounted cloud folders (fetched once into a size-capped, auto-cleaned cache).
  * **Miller Columns (`Ctrl+3`):** macOS Finder-style multi-column cascading hierarchy navigation.
  * **Dual-Pane Commander (`Ctrl+4` / `F3`):** Two independent side-by-side browser panes with `F5` copy and `F6` move.
  * **Distraction-free Recents:** Starts on Recents on first launch and new windows, showing recently modified files across storage with clean titles and no redundant file-path clutter underneath.
* **First-class desktop input:** Single-click selects, double-click opens, right-click opens context menus, middle-click opens in a background tab, rubber-band marquee drag selection, and drag-and-drop between folders or from other apps.
* **Foldable touch controls:** Tap once to select and again to open. Hold a file to open its existing action menu and start multi-select; then tap more files. Search, new-folder, view, and settings actions stay on a compact bottom bar when folded.
* **Quick Look (`Space`):** Instant desktop preview for images, video frames (also from network shares), PDFs, audio waveforms, archives, and syntax-highlighted code with line numbers without launching heavy external viewers.
* **Archive filesystem:** Navigate into `.zip`, `.tar.gz`, `.tgz`, and `.tar` archives as virtual read-only folders, view contents, copy files out, and compress selections with one shortcut.
* **Network & cloud storage:** Connect directly to **Microsoft OneDrive** (Personal & Microsoft 365 accounts via native OAuth 2.0 PKCE / Device Code + Microsoft Graph v1.0), **SMB 2/3** (NTLM), **WebDAV / WebDAVS**, **FTP / FTPS**, and Android **Storage Access Framework** providers (**Google Drive**, external USB SSDs).
* **Connected Phone Integration:** Automatically discovers paired and connected Android phones over **Cross-Device Services** (`QuickAccessDocumentsProvider`), **USB MTP**, and **Bluetooth**, browsing live phone directories (`Alarms`, `Android`, `DCIM`, `Documents`, `Download`, `Movies`, `Music`, `Pictures`, etc.) wirelessly with human-friendly breadcrumbs (`Pixel 8a / Documents`) and incoming **Quick Share** integration.
* **ChromeOS compatibility (`Linux files` & Work Profile):** On compatible ChromeOS devices, auto-discovers the Linux development environment (`Linux files`) with one-click **Share with Linux** transfers and supports managed **Work / Personal Profile** switching via `CrossProfileApps`.
* **Command palette (`Ctrl+K`):** Spotlight-style fuzzy command launcher to run any operation or jump to any folder in milliseconds.
* **Complete system file, folder & archive handler:** Registers for `GET_CONTENT`, `OPEN_DOCUMENT`, `OPEN_DOCUMENT_TREE`, `ACTION_CREATE_DOCUMENT` ("Save As"), `VIEW_DOWNLOADS`, and `ACTION_VIEW` on folders and archives (`.zip`, `.tar.gz`, `.tgz`, `.tar`), with optional default handler onboarding. Asking Fold Finder to open a file such as an `.apk` opens the folder containing it with the file selected (Fold Finder never installs packages), and paths that go through hidden folders (e.g. `.gemini/…`) turn on hidden files for that session so the location is visible.

---

<h2 id="phone-and-cloud">Phone, Google Drive &amp; Microsoft OneDrive Integration</h2>

Fold Finder integrates with your paired Android phone, Google Drive, and Microsoft OneDrive right from the left navigation sidebar:

* **Microsoft OneDrive (Personal & Work/School):** Connect multiple Personal (`@outlook.com`, `@live.com`, `@hotmail.com`) and Microsoft 365 accounts directly from the **OneDrive** sidebar section via 1-click **Browser Sign-In (OAuth 2.0 + PKCE)** or **Sign In on Phone / Code** (`microsoft.com/devicelogin`). Mounts full top-level OneDrive roots (`onedrive://<account>`), expandable folder trees, live storage quota (`42.4 GB / 1.0 TB`), Microsoft Graph thumbnail previews, streaming downloads, chunked resumable uploads (> 4 MiB), server-side rename/move, and **Open in OneDrive Web**, with tokens encrypted in `AndroidKeyStore`.
* **Wireless & Wired Phone Access (`Pixel 8a` / `Pixel 9`):** Detects your paired phone via Cross-Device Services, Bluetooth, or USB MTP. When `MANAGE_DOCUMENTS` is granted via [ADB setup](#adb-direct-mounts), Fold Finder mounts `QuickAccessDocumentsProvider` directly with zero prompts (`Pixel 8a/Documents`) and live reconnect updates; on standard unprivileged installs, Fold Finder supports side-by-side system **Files** drag-and-drop, SAF folder mounts, and incoming **Quick Share** folders out of the box.
* **Google Drive in Sidebar:** Google Drive appears natively in the sidebar with its multicolor Drive icon—mounting `My Drive` directly when `MANAGE_DOCUMENTS` is granted, or delegating folder mounts to the system document tree selector and persisting read/write access across reboots. Because Fold Finder isn't a system pre-installed app, Android doesn't let it mount the top level of `My Drive` on retail builds; the mount dialog explains this and walks you through mounting a specific folder inside your Drive instead.

<p align="center">
  <img src="docs/images/mock_5_onedrive.jpg" width="900" alt="Fold Finder Microsoft OneDrive integration showing Personal and Work OneDrive accounts in the sidebar with live storage quota, folder tree, file details, and Open in OneDrive Web preview pane" />
  <br>
  <sub>Native Microsoft OneDrive integration: Personal &amp; Microsoft 365 accounts with full top-level folder trees, live storage quota, Graph previews, and Open in OneDrive Web.</sub>
</p>

<p align="center">
  <img src="docs/images/mock_4_phone_drive.jpg" width="900" alt="Fold Finder Phone and Google Drive integration showing Pixel 9 paired in Quick access with the 13 standard Android folders and Google Drive in Network and cloud" />
  <br>
  <sub>Paired Phone ("Pixel 9") showing the 13 standard Android folders with clean labels alongside Google Drive in the Network &amp; cloud sidebar.</sub>
</p>

<p align="center">
  <img src="docs/images/mock_2_smb.jpg" width="900" alt="Fold Finder Connect to Server dialog showing SMB, WebDAV, and FTP configuration over a network folder" />
  <br>
  <sub>Connect to local NAS, WebDAV clouds, and FTP servers with credentials safely encrypted in Android Keystore.</sub>
</p>

---

## Made for foldables and large screens

Folded mode keeps common actions within easy reach on a compact touch bar. Unfolded, the larger display gives you room for tabs, Miller columns, dual-pane browsing, and desktop-style input. ChromeOS and other large-screen Android devices are also supported.

Fold Finder adapts between folded Android phones, unfolded foldables, tablets, and desktop-sized Android windows:

* **Full-height desktop windowing:** Fold Finder opts into Android 15 desktop caption management (`android:defaultWidth="1360dp"`, `android:defaultHeight="1000dp"`), matching the vertical and horizontal footprint of the system Files app while placing folder tabs directly into the native caption area.
* **Complete keyboard workflow:** Every desktop shortcut you expect works out of the box — `Ctrl+C`, `Ctrl+X`, `Ctrl+V`, `Ctrl+D` (Duplicate), `F2` (Rename), `Ctrl+Shift+R` (Batch rename), `Del` (Trash), `Shift+Del` (Permanent delete), `Ctrl+Z` (Undo), `Ctrl+Y` (Redo), and `Ctrl+L` (Address bar). Press `F1` anytime for the complete shortcut cheatsheet.
* **Trackpad & mouse precision:** Smooth scrolling, right-click context menus, horizontal wheel panning, and multi-file drag-and-drop with hover targets.
* **Theme matching:** Expressive Light, Dark, and System Auto appearance, adapting window captions and tonal color palettes dynamically.
* **Deep system info:** Detailed POSIX properties (`Ctrl+I` / `Alt+Enter`), inode, octal permissions (`rwxr-xr-x`), file system free/total capacity, and background streaming SHA-256 and CRC32 checksum generation.

<p align="center">
  <img src="docs/images/mock_3_dark_contextmenu.jpg" width="900" alt="Fold Finder Dark Theme design mockup with rich thumbnail grid and desktop right-click context menu" />
  <br>
  <sub>Design concept mockup: Expressive Dark theme with thumbnail grid view, color tags, and full desktop right-click menu.</sub>
</p>

---

<h2 id="limitations">Known Limitations</h2>

Because Fold Finder is distributed as a standalone open-source application (without platform OS signing keys), Android's `android.permission.MANAGE_DOCUMENTS` (`signature|role`) security boundary determines how external `DocumentsProvider` authorities mount:

* **Standard Retail Installs (`user` builds without `MANAGE_DOCUMENTS`):** Android restricts direct `content://<authority>/roots` enumeration on **Cross-Device Phone** (`com.google.ambient.streaming.multidevicesync.quickaccess`), **Google Drive** (`com.google.android.apps.docs.storage`), **Linux files** (`com.android.virtualization.terminal.documents`), and **USB MTP** (`com.android.mtp.documents`) to packages holding `MANAGE_DOCUMENTS`. On unprivileged retail builds:
  * **Google Drive, Linux files & USB MTP:** Clicking these entries in the sidebar launches Android's **Storage Access Framework (`ACTION_OPEN_DOCUMENT_TREE`)** picker so you can grant folder access once and persist it across reboots (multiple Drive folders can be mounted side by side as `Drive · <Folder>`).
  * **Cross-Device Phone:** Because Cross-Device `QuickAccessDocumentsProvider` hides its root from third-party `OPEN_DOCUMENT_TREE` pickers on retail builds, Fold Finder detects your connected phone via Bluetooth (`BLUETOOTH_CONNECT`) and offers one-click **Browse phone in Files window** (launching a side-by-side desktop Files window where you can drag-and-drop files straight into Fold Finder) alongside **Import phone folder…** and **Quick Share** `Downloads` access.
* **Developer & Rooted Installs (`MANAGE_DOCUMENTS` granted via ADB):** On `userdebug` / `eng` compatible ChromeOS devices or rooted Android devices, granting `MANAGE_DOCUMENTS` via ADB ([instructions below](#adb-direct-mounts)) unlocks native, zero-prompt direct `doc://` mounting for **Cross-Device Phone (`Pixel`)**, top-level **Google Drive (`My Drive`)**, **Linux files**, and **USB MTP**, complete with live `ContentObserver` connect/disconnect updates.

---

## Install

**[⬇ Download FoldFinder.apk](https://github.com/poinncare/fold-finder/releases/latest)** (about 8 MB; universal APK for supported Android devices, including ChromeOS devices).

1. **Download the APK:** Click the link above to download **`FoldFinder.apk`**.
2. **Open the file:** Click the download notification in Chrome, or locate `FoldFinder.apk` in your `Downloads` folder.
3. **Allow install:** If Android asks to permit installing unknown apps, click **Settings**, enable **Allow from this source**, and tap **Install**.
4. **Grant storage permission:** On first launch, grant **All files access** (`MANAGE_EXTERNAL_STORAGE`) so Fold Finder can manage your local directories, SD cards, and external drives.

> **Updating:** Simply install newer versions of `FoldFinder.apk` directly over your existing installation. Your pinned folders, bookmarks, saved server credentials, and settings will remain preserved.

<h3 id="adb-direct-mounts">Optional: Granting Permissions &amp; Direct Mounts via ADB</h3>

If you have `adb` connected to your Android device (note that multi-user ChromeOS multi-user sessions run the active desktop session under a foreground user such as `User 10`, resolved automatically via `am get-current-user` below):

#### 1. Standard ADB (`user` &amp; `userdebug` builds — no root required)

Grant **All files access** (`MANAGE_EXTERNAL_STORAGE`) and **Nearby devices** (`BLUETOOTH_CONNECT`) without navigating through Settings prompts:

```bash
USER_ID=$(adb shell am get-current-user | tr -d '\r')
adb shell appops set --user "$USER_ID" com.poinncare.foldfinder MANAGE_EXTERNAL_STORAGE allow
adb shell pm grant --user "$USER_ID" com.poinncare.foldfinder android.permission.BLUETOOTH_CONNECT
```

#### 2. Direct Phone, Google Drive &amp; Linux Mounts (`userdebug` / `eng` or rooted builds)

On developer (`userdebug` / `eng`) images where `adb root` is available, you can also grant `android.permission.MANAGE_DOCUMENTS` directly. This unlocks zero-prompt native sidebar mounts for **Cross-Device Phone (`Pixel`)**, top-level **Google Drive (`My Drive`)**, **Linux files**, and **USB MTP** without displacing the system Files app (`com.google.android.filesapp` retains `SYSTEM_DOCUMENT_MANAGER`), and the grant persists across reboots and APK updates:

```bash
USER_ID=$(adb shell am get-current-user | tr -d '\r')
adb shell appops set --user "$USER_ID" com.poinncare.foldfinder MANAGE_EXTERNAL_STORAGE allow
adb shell pm grant --user "$USER_ID" com.poinncare.foldfinder android.permission.BLUETOOTH_CONNECT
# Grant MANAGE_DOCUMENTS as root (use `adb shell su 0 pm grant ...` over TCP/SSH tunnels, or `adb root` + `adb shell pm grant ...` over USB):
adb shell su 0 pm grant --user "$USER_ID" com.poinncare.foldfinder android.permission.MANAGE_DOCUMENTS
adb shell am force-stop --user "$USER_ID" com.poinncare.foldfinder
```

> **Why `adb root` is required for `MANAGE_DOCUMENTS`:** Android defines `MANAGE_DOCUMENTS` with `protectionLevel="signature|role"`. Android's `PermissionService` only permits `ROOT_UID` / `SYSTEM_UID` (or `PermissionController`) to grant role-managed permissions via `pm grant`, and `android.app.role.SYSTEM_DOCUMENT_MANAGER` is marked `static="true" systemOnly="true"` without `allowBypassingQualification`. To revert back to standard retail SAF fallback mode for testing on a `userdebug` device, run:
> ```bash
> USER_ID=$(adb shell am get-current-user | tr -d '\r')
> adb shell su 0 pm revoke --user "$USER_ID" com.poinncare.foldfinder android.permission.MANAGE_DOCUMENTS
> adb shell am force-stop --user "$USER_ID" com.poinncare.foldfinder
> ```

---

## Privacy & Security

* **Zero telemetry, zero ads:** Fold Finder contains no trackers, advertising SDKs, analytics, or third-party tracking scripts.
* **Credentials secured with Keystore:** Server passwords for SMB, WebDAV, and FTP shares and Microsoft OneDrive OAuth tokens are encrypted using hardware-backed AES-256-GCM via the Android Keystore.
* **Hardened file operations:** Built-in safeguards against zip-slip and tar-symlink vulnerabilities, symlink recursion loops, `FileProvider` symlink traversal, `onedrive://` / `gdrive://` / `phone://` path & SSRF guards, HMAC-authenticated internal window intents, and corrupted network data.
* **Strict backup exclusions:** Credentials, OneDrive OAuth tokens (`onedrive_accounts.xml`), and server auth tokens are explicitly excluded from cloud backups and device transfers (`dataExtractionRules` & `backup_rules`).
* **Audited & tested:** Backed by 280+ automated unit tests, property-based fuzzers (560,000+ iterations), WCAG 2.1 AA accessibility checks, and headless Robolectric UI integration tests. See [SECURITY.md](SECURITY.md) for vulnerability reporting.

---

## How it's built

Fold Finder is written in 100% modern Kotlin with Jetpack Compose:

* **Language & Tooling:** Kotlin 2.1, Jetpack Compose 1.7, Material 3 Expressive, Gradle 8.11, Android SDK 36 (Android 15+ Desktop Windowing).
* **Storage & Network Engines:**
  * Local & Phone: Java NIO, Android StorageManager & Cross-Device discovery (`LocalFileSystem`, `PhoneFileSystem`, `SafFileSystem`).
  * Microsoft OneDrive: Pure-Kotlin OAuth 2.0 PKCE / Device Code & Microsoft Graph v1.0 engine (`OneDriveAuthManager`, `OneDriveRestFileSystem`) with chunked resumable upload sessions over OkHttp.
  * Archives: Apache Commons Compress (`ZipFileSystem` supporting `.zip`, `.tar.gz`, `.tgz`, `.tar` with symlink/traversal guards).
  * SMB: `smbj` SMB2/SMB3 client with NTLM authentication.
  * WebDAV: OkHttp with streaming bodies and safe XML pull parser.
  * FTP/FTPS: Apache Commons Net with TLS explicit encryption.
  * Image Loading: Coil Compose with thumbnail downsampling.

```bash
# Clone and build directly in the Linux terminal
git clone https://github.com/poinncare/fold-finder.git
cd fold-finder
bash build.sh assembleDebug        # Builds app/build/outputs/apk/debug/FoldFinder-debug.apk
bash build.sh testDebugUnitTest    # Runs all 280+ unit, UI, security, and fuzz tests
```

---

## Development and compatibility

The project is developed and tested with Kotlin, Gradle, Robolectric, and Compose UI tests. The APK has no native C/C++ dependencies (`.so`) and supports compatible Android foldables, tablets, and large-screen devices. ChromeOS devices are supported as a secondary use case, including Intel x86_64 and Qualcomm Snapdragon ARM64 hardware.

---

<h2 id="about-this-project">About this project</h2>

Fold Finder is an independent, open-source Android file manager focused on foldable phones, with compact touch controls when folded and a spacious workspace when unfolded.

It is not affiliated with, endorsed by, or sponsored by Google or any employer. See [CONTRIBUTING.md](CONTRIBUTING.md) if you'd like to contribute.

---

## Licenses

* **Fold Finder source code:** Licensed under the [Apache License, Version 2.0](LICENSE).
* **Third-Party Libraries:** Built using open-source libraries including AndroidX, Jetpack Compose, smbj, OkHttp, Commons Compress, and Commons Net. Complete license texts and attributions are available in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

<p align="center"><sub>Crafted for Android foldables and large screens.</sub></p>
