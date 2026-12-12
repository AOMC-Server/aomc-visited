# AOMC Webmapper

A Fabric mod for the About Oliver Minecraft server. This mod records where you've been and 
automatically prepares Xaero exports that you can upload to the community webmap at https://map.diorite.xyz, or upload it directly.

It only works on the AOMC Vanilla server; anywhere else it stays off.

Requires Xaero World Map. Built and tested on Xaero World Map v1.47.3, but it may work on other versions!

## How to use

1. Once, before your first upload: log in to https://map.diorite.xyz, make an API token under Settings, and type
   **`/webmapper token <token>`**.
2. Open the world map to see areas the mod has recorded: green outline around areas the export will include,
   green fill on areas that are new or changed.
3. When you're done, type **`/webmapper upload`**. It exports every dimension you've been in (the game may
   freeze for a few seconds), uploads the images to the webmap, and **marks them as uploaded** once the
   webmap has processed them, so your next upload only contains new areas.

To check the images before uploading, use **`/webmapper export`** instead: it opens the exports folder, and
the chat message has an **[Upload]** button per dimension. You can also upload the images yourself on the
webmap, then click **[Mark as uploaded]**.

If you have a resource pack on, the mod offers to turn it off
for the export and back on afterwards, since they can change the map's colours.

If you don't export before logging off, the mod keeps what you mapped, so you can continue with the last session.
If you come back after more than six hours, it reminds you that the map data may be out of date, and you
can choose to continue with the last session or clear the data to start a new session.

## Commands

| Command | What it does |
|---|---|
| `/webmapper` | How many chunks are recorded in each dimension |
| `/webmapper upload [overworld\|the_nether\|the_end]` | Export, upload to the webmap, and mark as uploaded (asks to confirm) |
| `/webmapper export [overworld\|the_nether\|the_end]` | Export what you've mapped, cleaned and ready to upload |
| `/webmapper token <token>` | Save your webmap API token (`/webmapper token forget` removes it) |
| `/webmapper mark-uploaded` | Mark the latest export as uploaded (same as the button) |
| `/webmapper on\|off` | Turn the mod on or off: when off, nothing is recorded or shown |
| `/webmapper overlay on\|off` | Show or hide the green overlay on Xaero's map |
| `/webmapper clear` | Forget what's recorded in your current dimension (asks to confirm) |
| `/webmapper clear all` | Forget everything recorded on this server (asks to confirm) |
| `/webmapper help` | List these commands in game |

`/visited` works the same as `/webmapper`, e.g. `/visited upload`.

## Building

`./gradlew build` with Java 25. See `contributing.md` for development notes.
