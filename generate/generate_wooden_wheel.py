#!/usr/bin/env python3
"""
Generate the wooden wheel assets for TFC Aeronautics.

One wheel per TFC wood species (20 of them), each a separate item:
  tfc_aeronautics:wood/wheel/<wood>

Output:
  src/generated/resources/assets/tfc_aeronautics/models/item/wood/wheel/<wood>.json
      the item model — a `neoforge:obj` model that points at the shared
      geometry in src/main/resources/.../models/item/wood/wheel/item.obj and
      binds the "wood" material to that species' TFC plank texture. The
      geometry is shared, only the texture binding differs per wood.

  src/generated/resources/assets/tfc_aeronautics/textures/block/wooden_wheel/steel.png
      a 16x16 steel texture for the rim band, hub cap and axle.

  src/generated/resources/data/tfc_aeronautics/recipe/crafting/wood/wheel/<wood>.json
      the crafting recipe: eight pieces of lumber in the diamond pattern
      ["lll","lsl","lll"] around a stick.
"""
from pathlib import Path

from PIL import Image, ImageDraw

from _common import GEN, WOODS

MODEL_DIR = "assets/tfc_aeronautics/models/item/wood/wheel"
RECIPE_DIR = GEN / "data" / "tfc_aeronautics" / "recipe" / "crafting" / "wood" / "wheel"
STEEL_TEXTURE = "assets/tfc_aeronautics/textures/block/wooden_wheel/steel.png"

# The wheel model is authored STANDING (disc in the XY plane, axle along Z, centre at
# 0.5/0.5/0.5), so the `display` transforms only have to place it in the slot.
#
# Vanilla applies an item transform as translate -> rotate -> scale about the MODEL
# ORIGIN and only afterwards shifts the model by -0.5/-0.5/-0.5 (verified in the
# ItemRenderer bytecode), so a model whose centre is at c ends up at
#     scale * R * (c + translation) - 0.5
# and the translation that puts the wheel's centre back at the origin is
#     t = R^-1 * (0.5/scale) - c
# which is what the numbers below are. Only single-axis rotations are used so the
# result does not depend on the Euler order.
MODEL_TEMPLATE = """{{
  "parent": "block/air",
  "ambientocclusion": false,
  "textures": {{
    "wood": "tfc:block/wood/planks/{wood}",
    "steel": "tfc_aeronautics:block/wooden_wheel/steel",
    "particle": "tfc:block/wood/planks/{wood}"
  }},
  "loader": "neoforge:obj",
  "automatic_culling": false,
  "flip_v": true,
  "model": "tfc_aeronautics:models/item/wood/wheel/item.obj",
  "display": {{
    "gui": {{
      "rotation": [30, 0, 0],
      "translation": [0.6111, 1.0178, -0.0933],
      "scale": [0.45, 0.45, 0.45]
    }},
    "fixed": {{
      "rotation": [0, 0, 0],
      "translation": [0.3333, 0.3333, 0.3333],
      "scale": [0.6, 0.6, 0.6]
    }},
    "thirdperson_righthand": {{
      "rotation": [30, 0, 0],
      "translation": [0.8333, 3.8213, -0.012],
      "scale": [0.375, 0.375, 0.375]
    }},
    "thirdperson_lefthand": {{
      "rotation": [30, 0, 0],
      "translation": [0.8333, 3.8213, -0.012],
      "scale": [0.375, 0.375, 0.375]
    }},
    "firstperson_righthand": {{
      "rotation": [0, 0, 0],
      "translation": [0.75, 0.75, 0.75],
      "scale": [0.4, 0.4, 0.4]
    }},
    "firstperson_lefthand": {{
      "rotation": [0, 0, 0],
      "translation": [0.75, 0.75, 0.75],
      "scale": [0.4, 0.4, 0.4]
    }},
    "ground": {{
      "rotation": [0, 0, 0],
      "translation": [1.5, 4.5, 1.5],
      "scale": [0.25, 0.25, 0.25]
    }}
  }}
}}
"""

RECIPE_TEMPLATE = """{{
  "type": "minecraft:crafting_shaped",
  "category": "misc",
  "show_notification": false,
  "key": {{
    "l": {{ "item": "tfc:wood/lumber/{wood}" }},
    "s": {{ "item": "minecraft:stick" }}
  }},
  "pattern": [ "lll", "lsl", "lll" ],
  "result": {{ "count": 1, "id": "tfc_aeronautics:wood/wheel/{wood}" }}
}}
"""


def write_steel_texture() -> None:
    """A small brushed-steel texture for the band, hub cap and axle."""
    size = 16
    img = Image.new("RGBA", (size, size), (138, 143, 150, 255))
    draw = ImageDraw.Draw(img)
    for y in range(size):
        # Horizontal brushing, two shades so the band does not read as flat grey.
        shade = 150 if y % 4 == 0 else (120 if y % 4 == 2 else 138)
        draw.line([(0, y), (size, y)], fill=(shade, shade + 5, shade + 12, 255))
    for x in (3, 11):
        draw.point((x, (x * 7) % size), fill=(96, 100, 106, 255))
    path = GEN / STEEL_TEXTURE
    path.parent.mkdir(parents=True, exist_ok=True)
    img.save(path)


def main() -> int:
    count = 0

    for wood in WOODS:
        path = GEN / f"{MODEL_DIR}/{wood}.json"
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(MODEL_TEMPLATE.format(wood=wood))
        count += 1

    RECIPE_DIR.mkdir(parents=True, exist_ok=True)
    for wood in WOODS:
        (RECIPE_DIR / f"{wood}.json").write_text(RECIPE_TEMPLATE.format(wood=wood))
        count += 1

    write_steel_texture()
    count += 1

    print(f"  wheels: {len(WOODS)} models + {len(WOODS)} recipes + steel texture")
    return count


if __name__ == "__main__":
    raise SystemExit(main())
