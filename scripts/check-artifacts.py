#!/usr/bin/env python3
"""Check the offline native renderer and packaged notices."""
from pathlib import Path
import xml.etree.ElementTree as ET
import zipfile
ROOT = Path(__file__).resolve().parent.parent
for path in (ROOT / "res").rglob("*.xml"):
    ET.parse(path)
with zipfile.ZipFile(ROOT / "build/rainforest-cascade.apk") as apk:
    for name in ("NOTICE", "LICENSE", "nature.vert", "nature.frag", "sky.vert", "sky.frag", "forest-materials.png", "leaf-materials.png"):
        source = ROOT / name if name in ("NOTICE", "LICENSE") else ROOT / "assets" / name
        assert apk.read("assets/" + name) == source.read_bytes(), name
    assert not any(name.endswith(".mp4") for name in apk.namelist()), "Remove obsolete recordings"
    assert not any(name.endswith("waterfall.frag") for name in apk.namelist())
print("Native scene shaders, notices and offline package are valid.")
