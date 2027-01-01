# How the Telegram X patches work

Telegram X is obfuscated with R8, so most names change with every version. Two things are not obfuscated, because native
code or resources need their names:

- `org.drinkless.tdlib`, the Java interface of TDLib. TDLib is the library that does everything that involves Telegram.
- Strings, resource names, and the names of theme colors and properties.

The patches use these as much as possible.

## The TDLib hook

```
Telegram X  ── request ──>  TdlibHook.send     ──>  TDLib
            <── result ───  TdlibHook.receive  <──
            <── update ───
```

`tdlibHookPatch` replaces the two calls to the native methods of `Client` with calls to `TdlibHook`. A patch calls
`addTdlibInterceptor` with a class that implements `TdlibInterceptor`, which can

- change a request, or answer it without sending it to Telegram (`onRequest`),
- change or remove an update (`onUpdate`),
- change a result (`onResult`).

`ChatStore` and `MessageStore` always run first, and remember what Telegram really sent. Use `StoredMessage.isRestricted`
instead of `canBeSaved`, for example, because another interceptor may have changed that.

`TdlibHook.request` sends a request of the extension itself, and `injectUpdate` gives the app an update that TDLib never
sent. This is how a custom name appears everywhere without a restart.

| Patch                                | What it uses                                                                                |
|--------------------------------------|---------------------------------------------------------------------------------------------|
| Remove Telegram X sponsored messages | Answers the requests for ads with an empty result, and removes the channel of a proxy       |
| Hide birthday suggestion             | Removes `SuggestedActionSetBirthdate` from `UpdateSuggestedActions`                         |
| Unlock restricted content            | Changes `hasProtectedContent`, `canBeSaved` and `MessageProperties`, and replaces forwarding |
| Custom channel names                 | Changes the title of chats. The menu item needs fingerprints.                               |
| Keep deleted messages                | Replaces `UpdateDeleteMessages` with an edit that adds a mark                               |
| Reveal spoilers                      | Removes the spoiler formatting of received messages                                         |
| Ghost mode                           | Answers `ViewMessages`, `OpenMessageContent` and `SendChatAction`, and changes `online`     |

### Restricted content

The app blocks saving, copying and screenshots itself, because of flags that Telegram sends. Changing these flags is
enough for that. Forwarding is different, because the server rejects it. `RestrictedForwarder` downloads the files,
copies them so Telegram sees new files, and sends new messages. These have no link to the original.

Only groups and channels are changed. Private chats, secret chats, disappearing messages and paid media are not.

A channel owner sees "Restrict saving content" as turned off in the app, because the app gets the changed flag.

## Patches with fingerprints

**Hide pinned messages.** The app saves for each chat which pinned message was closed last, with a key that has
`dismiss_pinned_` in it. The patch replaces reading this value, so each chat starts as if it was closed. "Pinned
message" in the menu of a chat shows them again, and the extension remembers that for the chat.

**Reliable file saving.** The app copies a file to the music or download folder itself. It gives up without an error if
the name is already used, if Telegram suggests no name or a name with a slash, or if the copy fails. The patch replaces
this with the media database of Android, and shows an error if it fails.

**Monet accent theme.** All built-in themes are classes with a method that returns the color of an id. The code for them
is generated, with one large switch. The patch changes what this method returns. The id of a color is different in each
version, but the app has a map with the name of each, and `MonetThemePatch.java` has a list of names and what they are
used for. The names are in `colors-and-properties.xml` of the
[source code](https://github.com/TGX-Android/Telegram-X/blob/main/app/src/main/other/themes/colors-and-properties.xml).
Colors with a meaning, such as errors and avatars, are not in the list. Themes that the user created are not changed.

**Disable update checks.** An official update is signed with another key, so Android cannot install it over the patched
app.

**Settings.** "Low Mist" is a row in the settings of the app that opens an activity of the extension. It only shows the
settings of patches that were applied.
