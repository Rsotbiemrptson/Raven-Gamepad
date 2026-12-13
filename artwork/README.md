# In-app artwork

The committed `res/drawable-nodpi/raven_gamepad_inapp.png` is the transparent sidebar/About export of the owner-approved December 12 Raven template. The launcher continues to use `raven_gamepad.png`, with its opaque charcoal rounded tile.

Both share the fixed 1254 x 1254 canvas and artwork placement. Only the bottom feather is recolored to Gamepad's default #0070CC. The controller symbol is inserted in the designated 340 x 280 central area. UI accents never recolor this artwork. Sidebar and About bounds remain 40 dp and 72 dp.

`build-inapp.py` optionally regenerates the foreground using Pillow and the retained inputs. No image tooling is required for normal APK builds. Source PNGs are authoritative and included with the corresponding source.
