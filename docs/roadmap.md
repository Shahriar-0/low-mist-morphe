# Roadmap

What [HushTelegram](https://github.com/SysAdminDoc/HushTelegram) can do, and what of it Low Mist has. HushTelegram
patches the official Telegram app. Telegram X is a different app with its own code, so each feature is written from
scratch here, and some make no sense for it.

HushTelegram had 84 patches when this was written.

| State | Features |
|---|---|
| Done | 16 |
| Already part of Telegram X | 7 |
| Next | 10 |
| Later | 31 |
| Telegram X has nothing like it | 11 |
| Not planned | 9 |

## Requested, and not from HushTelegram

| Feature | State |
|---|---|
| Stop asking for a birthday | Done: Hide birthday suggestion |
| Music that is sometimes not saved | Done: Reliable file saving |
| Forward and save from private channels, and take screenshots | Done: Unlock restricted content |
| Hide pins by default | Done: Hide pinned messages |
| Custom names for channels | Done: Custom channel names |
| Hide the accounts you block | **New:** Hide people and messages |
| Hide people without blocking them, only on this device | **New:** Hide people and messages |
| Export and import | **New:** Settings > Low Mist > Backup |

## Done

| HushTelegram | Low Mist |
|---|---|
| Hide ads | Remove Telegram X sponsored messages |
| Hide sponsored proxy channel | Remove Telegram X sponsored messages |
| Hide promotional banners | Hide birthday suggestion. Telegram X has no other banners of this kind. |
| Bypass channel restrictions | Unlock restricted content, for saving, copying, forwarding and screenshots. Opening chats that Telegram blocks is not part of it. |
| Keep deleted messages | Keep deleted messages, until the chat is loaded again |
| Reveal spoilers | Reveal spoilers |
| Disable update checks | Disable update checks |
| Dynamic colors | Monet accent theme |
| AMOLED black | Monet accent theme, with "Black background". Telegram X also has its own "Night Black". |
| Save downloaded files | Reliable file saving fixes saving a file. It does not copy every download by itself. |
| HushTelegram settings | Settings > Low Mist, with export and import |
| Hide blocked users in groups | **New:** Hide people and messages. Also hides the chat, and people you did not block. |
| Hide messages by keyword | **New:** Hide people and messages > Hidden words. No regular expressions yet. |
| Suppress screenshot notification | **New:** Ghost mode > Hide screenshot notice |
| Disable draft link previews | **New:** Ghost mode > Do not look up links |
| Ignore mentions in muted chats | **New:** Ignore mentions in muted chats |

## Already part of Telegram X

| HushTelegram | Where |
|---|---|
| Silence people outside your contacts | "Silence Non-Contacts" in the notification settings |
| Hide sender names when forwarding | "Send as copy" when forwarding, each time |
| Show user and chat IDs | "Show Peer IDs in Profiles" in the experimental settings |
| Use system font | "Use System Fonts" |
| Disable double-tap reactions | "Quick Reaction" can be turned off |
| Open links externally | "In-app Browser" can be turned off |
| Start the camera on the rear lens | "Start with rear-facing camera", for video messages |

## Next

In this order.

| HushTelegram | What it does |
|---|---|
| Strip link tracking | Remove utm_source and similar from links you open, copy or share |
| Message times with seconds | Show 9:41:27 instead of 9:41 |
| Exact numbers | Show 12,345 instead of 12.3K |
| My messages | Find your own messages in a group from its menu. The menu hook for this exists now. |
| Hide recommendations | Do not load similar channels and bots |
| Disable pull to archive | Do not open the archive by accident |
| Disable chat swipe actions | Do not change a chat by accident |
| Hide phone number | Cover your own number in the settings and profile |
| Turn off haptic feedback | No vibration for taps and long presses |
| Ask before sending a sticker | Also for GIFs and voice messages. Telegram X only asks before calls. |

Two additions to what is new also belong here: hiding the replies of others to hidden people, and hiding a person from
the menu of a message.

## Later

Possible, but each needs code of Telegram X to be found first, or is useful to fewer people. Some of them may turn out
to be unnecessary for Telegram X.

- Hide keyboard on scroll
- Hide contacts on Telegram
- Hide folder tab counters
- Hide Contacts tab
- Hide Send as button
- Hide time on stickers
- Change sticker size
- Turn off reaction effects
- Disable pull to next channel
- Add Repeat to the message menu
- Use normal paste
- Text direction
- Voice messages in the music player
- Play voice messages one at a time
- Keep videos muted on volume keys
- Proxy in the chat list menu
- Folders by chat type
- Gallery camera on tap
- Hide gallery camera tile
- Chat preview buttons
- Swipe back on profiles
- Hide channel bar buttons
- More app icons
- Lyrics and song dates
- Translate with an outside service
- Quiet contacts nag
- Faster downloads
- Keep captions with their photos
- Never send an uncropped photo
- Test server sign-in
- Install as a separate app

## Telegram X has nothing like it

Going by its source code.

| HushTelegram | Why |
|---|---|
| Hide Stories | Telegram X has no story bar |
| Hide Premium, gifts and Stars | Telegram X does not sell these |
| Hide popular apps | No list of apps in the search |
| Hide greeting stickers | No greeting stickers |
| Hide translate bar | No translate bar |
| Hide Telegram Features and Invite Friends | No such rows |
| Holiday look all year | No Santa hat or snow |
| Allow chat blur on slower phones | No chat blur |
| Black and white launch logo | Another launch screen |
| HushTelegram icon and name | The brand of HushTelegram |
| Disable analytics | The code for reports is not part of Telegram X |

## Not planned

| HushTelegram | Why |
|---|---|
| Bypass integrity check | Telegram can see it, and the patches do not need it |
| Free proxies | Sends your traffic through servers of strangers |
| Auto-forwarding rules | Telegram may limit an account that sends messages by itself |
| Bot token sign-in | Needs large changes for very few users |
| Disable call debug upload | To be looked at again if Telegram X really uploads these |
| Use registered Telegram API credentials | Only for people who build the app |
| Use registered Maps API key | Only for people who build the app |
| Repair Firebase push registration | Only needed if notifications do not arrive |
| UnifiedPush notifications | The same. It needs a large part of the app to change. |
