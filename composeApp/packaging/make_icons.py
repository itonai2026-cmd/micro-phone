"""Create desktop icon assets from the micro-phone master icon.

Usage: python make_icons.py composeApp/packaging   (needs Pillow)
"""
import sys
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parents[2]
SOURCE = ROOT / "assets" / "micro-phone-icon.png"
OUTPUT = Path(sys.argv[1])
SIZES = [256, 128, 64, 48, 32, 24, 16]

icon = Image.open(SOURCE).convert("RGBA")
icon = icon.resize((512, 512), Image.Resampling.LANCZOS)
icon.save(OUTPUT / "icon.png", optimize=True)
images = [icon.resize((size, size), Image.Resampling.LANCZOS) for size in SIZES]
images[0].save(
    OUTPUT / "icon.ico",
    sizes=[(size, size) for size in SIZES],
    append_images=images[1:],
)

store_assets = OUTPUT / "msix" / "Assets"
store_assets.mkdir(parents=True, exist_ok=True)
for name, size in [("StoreLogo.png", 50), ("Square44x44Logo.png", 44), ("Square150x150Logo.png", 150)]:
    icon.resize((size, size), Image.Resampling.LANCZOS).save(store_assets / name, optimize=True)

wide = Image.new("RGBA", (310, 150), (6, 25, 65, 255))
tile = icon.resize((140, 140), Image.Resampling.LANCZOS)
wide.alpha_composite(tile, ((310 - 140) // 2, (150 - 140) // 2))
wide.save(store_assets / "Wide310x150Logo.png", optimize=True)
