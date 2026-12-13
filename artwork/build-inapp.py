"""Optional artwork regeneration (Pillow). APK builds use the committed PNG.

Approved December 12 Raven template: fixed canvas, Raven placement and scale.
Only feather color and central app symbol vary. Launcher artwork is untouched.
"""
from pathlib import Path
from PIL import Image
import hashlib,json
P=Path(__file__).parent;R=P.parent
cutout=Image.open(P/'inputs/raven-cutout.png').convert('RGBA')
mask=Image.open(P/'inputs/feather-mask.png').convert('RGBA')
original=cutout.copy()
assert cutout.size==mask.size==(1254,1254)
for y in range(1254):
 for x in range(1254):
  if mask.getpixel((x,y))[3]:
   shade=min(1.12,max(.55,original.getpixel((x,y))[1]/200.0))
   cutout.putpixel((x,y),(0,min(255,round(112*shade)),min(255,round(204*shade)),255))
symbol=Image.open(P/'inputs/gamepad-symbol.png').convert('RGBA')
scale=min(340/symbol.width,280/symbol.height);w,h=round(symbol.width*scale),round(symbol.height*scale)
cutout.alpha_composite(symbol.resize((w,h),Image.Resampling.LANCZOS),(685-w//2,850-h//2))
assert cutout.getpixel((0,0))[3]==0 and cutout.getpixel((100,100))[3]==0
for y in range(1254):
 for x in range(1254):
  if not mask.getpixel((x,y))[3] and not (515<=x<855 and 710<=y<990):
   assert cutout.getpixel((x,y))==original.getpixel((x,y))
output=R/'res/drawable-nodpi/raven_gamepad_inapp.png';cutout.save(output)
report={'canvas':[1254,1254],'defaultFeather':'#0070CC','foregroundOnly':True,'outsideFeatherAndSymbolUnchanged':True,'fixedSymbolBox':[340,280],'iconSha256':hashlib.sha256(output.read_bytes()).hexdigest()}
(P/'INAPP-ICON-VERIFICATION.json').write_text(json.dumps(report,indent=2)+'\n')
print(json.dumps(report))
