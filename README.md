# Low Mist Patches

A collection of custom patches for Android applications, built for use with Morphe.

## ❓ About

Custom patches for multiple Android applications.


### How to use these patches

Click here to add these patches to Morphe: https://morphe.software/add-source?github=Shahriar-0/low-mist-morphe

## 🩹 Patches list

<!-- PATCHES_START EXPANDED -->
> **[v1.2.0-dev.1](https://github.com/Shahriar-0/low-mist-morphe/releases/tag/v1.2.0-dev.1)**&nbsp;&nbsp;•&nbsp;&nbsp;`dev`&nbsp;&nbsp;•&nbsp;&nbsp;11 patches total
<details open>
<summary>📦 Telegram X&nbsp;&nbsp;•&nbsp;&nbsp;11 patches</summary>
<br>

**🎯 Supported versions:**

| 0.29.3.1840-arm64-v8a | 0.29.3.1840-arm |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Custom channel names](#custom-channel-names) | Adds an option to the menu of channels and groups to give them another name that only you see. |  |
| [Disable update checks](#disable-update-checks) | Stops Telegram X from offering updates, which cannot be installed over a patched app. |  |
| [Ghost mode](#ghost-mode) | Adds options to hide read receipts, typing and being online. |  |
| [Hide birthday suggestion](#hide-birthday-suggestion) | Stops Telegram X from asking for a birthday. |  |
| [Hide pinned messages](#hide-pinned-messages) | Adds an option to hide the pinned messages of every chat until they are opened from the chat menu. |  |
| [Keep deleted messages](#keep-deleted-messages) | Adds an option to keep showing messages after the sender deletes them. |  |
| [Monet accent theme](#monet-accent-theme) | Adds an option to use the wallpaper colors of Android for the themes of Telegram X. Needs Android 12 or later. |  |
| [Reliable file saving](#reliable-file-saving) | Fixes saving music and other files, which sometimes does nothing and shows no error. |  |
| [Remove Telegram X sponsored messages](#remove-telegram-x-sponsored-messages) | Removes sponsored messages, search results and video ads, and the channel a proxy adds to the chat list. |  |
| [Reveal spoilers](#reveal-spoilers) | Adds an option to always show text and media that is hidden as a spoiler. |  |
| [Unlock restricted content](#unlock-restricted-content) | Allows saving, copying, forwarding and taking screenshots in channels and groups that restrict it. |  |

</details>

<!-- PATCHES_END -->

Open **Low Mist** in the settings of Telegram X to turn features on and off. The [roadmap](docs/roadmap.md) has what is
planned next.

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

On Windows, `scripts/dev.ps1` does all of this, and can also patch and install the app.
See [Development](docs/development.md), and [How the Telegram X patches work](docs/telegram-x.md).

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

Low Mist Patches are licensed under the [GNU General Public License v3.0](LICENSE)
