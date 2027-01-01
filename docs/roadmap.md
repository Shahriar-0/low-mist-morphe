# Roadmap

What [HushTelegram](https://github.com/SysAdminDoc/HushTelegram) can do, and what of it Low Mist has. HushTelegram
patches the official Telegram app. Telegram X is a different app with its own code, so each feature is written from
scratch here, and some make no sense for it.

HushTelegram had 84 patches when this was written.

| State | Features |
|---|---|
| Done | 24 |
| Already part of Telegram X | 9 |
| Next | 8 |
| Later | 23 |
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
| Hide the accounts you block | Done: Hide people and messages |
| Hide people without blocking them, only on this device | Done: Hide people and messages |
| Export and import | Done: Settings > Low Mist > Backup |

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
| Hide blocked users in groups | Hide people and messages. Also hides the chat, and people you did not block. |
| Hide messages by keyword | Hide people and messages > Hidden words. No regular expressions yet. |
| Suppress screenshot notification | Ghost mode > Hide screenshot notice |
| Disable draft link previews | Ghost mode > Do not look up links |
| Ignore mentions in muted chats | Ignore mentions in muted chats |
| Strip link tracking | **New:** Remove link tracking, for links you open, copy or share |
| Message times with seconds | **New:** Message times with seconds |
| My messages | **New:** My messages, in the menu of a group |
| Hide recommendations | **New:** Hide similar channels and bots |
| Disable pull to archive | **New:** Hide archive. Telegram X can only collapse the row, and pulling down shows it again. |
| Hide phone number | **New:** Hide phone number. Telegram X has it, but only testers can turn it on. |
| Turn off haptic feedback | **New:** Disable haptic feedback |
| Ask before sending a sticker | **New:** Ask before sending, also for GIFs, voice messages and video messages |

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
| Exact numbers | Members, views and reactions are never shortened |
| Disable chat swipe actions | The chat list has none. The ones for messages are "Swipe actions" in Themes and Chats. |

## Next

In this order.

| HushTelegram | What it does |
|---|---|
| Add Repeat to the message menu | Send a message to the same chat again |
| Hide keyboard on scroll | Close the keyboard when you scroll through a chat |
| Change sticker size | Smaller or larger stickers in chats |
| Hide time on stickers | Only the sticker, without the time on it |
| Play voice messages one at a time | Do not go on with the next one |
| Turn off reaction effects | No animation over the whole chat |
| Hide Send as button | No button to choose who you write as |
| Hide folder tab counters | No unread numbers on the folders |

Two additions to "Hide people and messages" also belong here: hiding the replies of others to hidden people, and hiding
a person from the menu of a message.

## Later

Possible, but each needs code of Telegram X to be found first, or is useful to fewer people. Some of them may turn out
to be unnecessary for Telegram X.

- Hide contacts on Telegram
- Hide Contacts tab
- Disable pull to next channel
- Use normal paste
- Text direction
- Voice messages in the music player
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
