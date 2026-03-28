# LOTRK — Texture Asset Tracker

All texture assets required for the mod to display correctly in-game.
Check off each item as it is created and committed.

---

## How to Read This Document

Each asset entry contains:
- **Path** — where the file must be placed in the project
- **Dimensions** — pixel size the file must be
- **Style** — art direction notes
- **Palette** — hex colour anchors (not strict; treat as mood references)
- **Visual Brief** — detailed description for the design agent
- **References** — real-world or in-universe sources to draw from

Minecraft item textures are **16 × 16 pixel art**.
SpellEngine spell icons are **64 × 64** and can be more painterly / detailed.

---

## Status Legend

| Symbol | Meaning |
|--------|---------|
| ⬜ | Not started |
| 🟨 | In progress |
| ✅ | Done & committed |

---

## 1. Spell Icons — `assets/lotrk/textures/spell/`

These appear in the SpellEngine HUD while the player holds a spell weapon/book.
They are also shown in the Spell Binding Table and spell tooltips.

---

### 1.1 `elven_mending.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/spell/elven_mending.png` |
| **Dimensions** | 64 × 64 px |
| **Style** | Soft painterly glow, circular composition, fine elvish detail |

**Palette**

| Role | Hex |
|------|-----|
| Background | `#0a0e18` — near-black deep indigo |
| Primary glow | `#c8f0d0` — cool pale green-white |
| Secondary glow | `#a0e8b8` — soft sage green |
| Gold accent | `#e8d080` — warm pale gold |
| Highlight | `#ffffff` — pure white bloom at centre |

**Visual Brief**

A circular icon depicting a single **Elvish leaf** (shaped like a silver beech or mallorn leaf) at the centre, backlit by a warm white radiance. The leaf is rendered in fine silver line-work with delicate veining. Around it, thin flowing lines of elvish light spiral outward — not runes, but organic swirling tendrils like auroral ribbons. The edges of the icon fade into deep indigo. The overall mood is **healing, ancient, serene** — the magic of Lórien, not explosive but quietly restorative. No harsh edges; everything glows softly.

**References**

- The Phial of Galadriel — soft white light, star-shaped bloom
- Lothlórien leaf clasp from the Fellowship
- The One Ring inscription glow, but in silver-green not gold-red

---

### 1.2 `elven_light.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/spell/elven_light.png` |
| **Dimensions** | 64 × 64 px |
| **Style** | Celestial, star-shaped, high contrast bloom |

**Palette**

| Role | Hex |
|------|-----|
| Background | `#060810` — deep midnight blue-black |
| Star body | `#f5f8ff` — near-white cool blue |
| Inner bloom | `#ffffff` — pure white |
| Outer rays | `#8ab4e8` — pale steel blue |
| Subtle fringe | `#d4c870` — pale starlight gold |

**Visual Brief**

The icon centres on a **eight-pointed star** — the Star of Eärendil — rendered with two overlapping four-pointed shapes slightly rotated. The star is brilliant white at its core, bleeding outward into cool blue rays. Each ray tapers to a fine point. Small secondary sparkles (3–5 pixels each) orbit the main star at varying distances, like distant stars in the night sky. The background is the black of deep space, with the faintest suggestion of a dark navy aurora at the edges. The icon should feel **celestial and piercing** — a light that cuts through darkness, not a warm hearth-fire but a cold, beautiful, eternal light.

**References**

- The Evening Star (Vingilot) in Tolkien's cosmology
- The Phial of Galadriel's star-bright flash
- Elvish star motifs from Tolkien's own drawings
- The flag of the House of Fëanor (star of eight points)

---

### 1.3 `istari_blast.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/spell/istari_blast.png` |
| **Dimensions** | 64 × 64 px |
| **Style** | Explosive radial burst, high-contrast white-gold, dynamic |

**Palette**

| Role | Hex |
|------|-----|
| Background | `#080a14` — near-black deep navy |
| Core blast | `#ffffff` — blinding white |
| Mid burst | `#f5e060` — hot gold-yellow |
| Outer ring | `#80a8f0` — electric light blue |
| Shockwave edge | `#304080` — deep blue-indigo |

**Visual Brief**

A **circular shockwave** viewed from above, as if the viewer is looking down at an explosion radiating outward from a single point. The centre is a blinding white disc. From it, a ring of gold-yellow energy expands outward, slightly jagged and uneven — not a perfect circle but one with subtle radial cracks and energy tendrils. At the outer edge of the explosion ring, the energy transitions to electric blue, suggesting the raw lightning-nature of Istari magic. Faint radiating lines (like cracks in the air) extend beyond the shockwave ring. In the very centre, barely visible, a tiny silhouette suggestion of a **wizard's staff** pointing downward (just a thin dark vertical line, 8–10 px, barely visible through the glare). The overall feeling is **cataclysmic raw power** — the moment Gandalf slams his staff into the Bridge of Khazad-dûm and says "You shall not pass."

**References**

- The Bridge of Khazad-dûm scene — white flash, staff strike
- Gandalf the White's transformation — blazing radiance
- Lightning bolt impact imagery — circular plasma shockwave
- Do NOT use: fire imagery (that is Sauron's domain)

---

### 1.4 `shadow_bolt.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/spell/shadow_bolt.png` |
| **Dimensions** | 64 × 64 px |
| **Style** | Jagged, asymmetric, cold and corrupting, sinister |

**Palette**

| Role | Hex |
|------|-----|
| Background | `#050508` — near-black with blue tinge |
| Shadow body | `#1a0a2e` — deep cold purple-black |
| Void core | `#000000` — absolute black |
| Accent wisps | `#6030a0` — dim dark violet |
| Fell glow | `#40c878` — sickly morgul-green, used sparingly |
| Edge bleed | `#180828` — very dark plum |

**Visual Brief**

A **jagged bolt of shadow** aimed diagonally across the icon (lower-left to upper-right). The bolt is not clean or geometric — it is ragged, irregular, with torn edges and wisps of dark smoke bleeding off it. The core of the bolt is absolute black, surrounded by a thin aura of dark violet. Along the edges, occasional flickers of a sickly, cold **morgul-green** (`#40c878`) appear — not bright, but dim and diseased, as if the bolt is both dark and tainted. Around the bolt, thin tendrils of smoke reach out like grasping fingers. The background is not fully black but a very deep, slightly textured dark — suggesting the veil between worlds. The entire icon should feel **cold, corrupting, and wrong** — the magic of the Nazgûl, the Black Breath made visible.

**References**

- The Morgul blade — cold, black metal, green gleam
- The Nazgûl shriek — darkness with a hint of green-black corruption
- Sauron's shadow-fire imagery (but desaturated, cold, not warm)
- The Dead Marshes — pale lights in dark water, sickly and beautiful

---

## 2. Spell Book Item Textures — `assets/lotrk/textures/item/spell_book/`

These appear in the player's inventory and hotbar when holding a spell book.
Standard Minecraft item pixel art: **16 × 16**, no anti-aliasing, hard pixel edges.

---

### 2.1 `elven.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_book/elven.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, clean, light-toned, elegant |

**Palette**

| Role | Hex |
|------|-----|
| Cover | `#d8e8d0` — pale silver-green |
| Cover shadow | `#a0b898` — muted sage |
| Binding/spine | `#c8c060` — dull pale gold |
| Clasp | `#e8e8c0` — light gold-white |
| Page edges | `#f0f0e8` — off-white |
| Rune/motif | `#788860` — muted forest green |

**Visual Brief**

A slender book lying at a slight angle (classic Minecraft item tilt). The **cover is pale silver-green** with a faint single-pixel **leaf motif** in the centre — just a simple four-pixel cross-and-curve shape suggesting an elvish leaf. The binding runs along the left edge in pale gold. A small **star-shaped clasp** appears on the right side (a 2×2 cluster of gold pixels). Page edges are visible along the top and right as off-white pixels. The overall form is **delicate and refined** — cleaner and thinner than a typical Minecraft book. No bold colours; everything is muted and pale, as if the book itself is made of something otherworldly.

---

### 2.2 `istari.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_book/istari.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, weathered, rich-toned, weighty |

**Palette**

| Role | Hex |
|------|-----|
| Cover | `#284870` — deep slate blue |
| Cover shadow | `#182838` — near-black navy |
| Binding/spine | `#886828` — aged bronze-brown |
| Clasp | `#d0a030` — warm gold |
| Page edges | `#e8e0c8` — aged parchment |
| Rune/motif | `#a0c0e0` — pale blue |

**Visual Brief**

A **thick, heavy tome** — wider than the Elven book, with a clearly weathered appearance. The cover is deep slate blue. Along the spine, aged bronze-brown binding wraps with small single-pixel rivets or stitching marks. At the centre of the cover, a simple **staff symbol** — a single vertical line of 4 pixels with a 3-pixel crossbar near the top (like a simplified ⊤ shape) — rendered in pale blue against the dark cover. A **gold clasp** sits at the book's right edge: two pixels of gold. Page edges show as aged parchment along the top. This book should look **ancient and substantial**, the kind of tome a wizard carries across ages.

---

### 2.3 `shadow.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_book/shadow.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, near-black, sinister, minimal |

**Palette**

| Role | Hex |
|------|-----|
| Cover | `#180820` — near-black deep plum |
| Cover shadow | `#080410` — absolute shadow |
| Binding/spine | `#600820` — dark blood-red |
| Clasp | `#401040` — dark purple |
| Page edges | `#d0c8b8` — aged pale parchment |
| Eye motif | `#803010` — dark ember red |

**Visual Brief**

A **dark, compact book** that almost blends into shadows. The cover is near-black plum. The spine binding is dark blood-red, the most visible colour on the cover. At the centre, a simple **vertical eye shape** — an oval of 3×5 pixels with a single dark-red pixel for the pupil — sits silently on the cover. The clasp is dark purple (barely visible). Page edges are the most visible bright element: a strip of aged parchment pixels along the right and top, creating stark contrast with the black cover. This book should feel like it **should not exist** — something that radiates wrongness even as an inventory icon. Less is more; the darkness IS the design.

---

## 3. Spell Scroll Item Textures — `assets/lotrk/textures/item/spell_scroll/`

These appear in inventory when a spell scroll is found as loot or unbound from a book.
Standard Minecraft item pixel art: **16 × 16**.

---

### 3.1 `elven.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_scroll/elven.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, delicate, silver-toned |

**Palette**

| Role | Hex |
|------|-----|
| Parchment | `#e8f0e0` — pale green-white, almost luminous |
| Scroll ends | `#c8d0b8` — slightly darker for shadow |
| Roll shadow | `#a0a890` — mid-tone for depth |
| Text/ink | `#607858` — muted silver-green |
| Tie/ribbon | `#d0c878` — pale gold |

**Visual Brief**

A rolled scroll viewed from a 3/4 angle (top-left roll visible, bottom-right roll visible). The parchment is **unusually pale — almost luminous** — as if the Elvish script written on it gives off faint light. The rolls at top and bottom are gently shaded with 1-pixel shadows. On the flat body of the scroll, 3–4 horizontal lines of single-pixel **elvish ink marks** (thin, spaced, slightly organic) suggest writing. A tiny **gold tie-ribbon** wraps the middle in a 2-pixel band. Clean, refined, unmistakably not a human-made document.

---

### 3.2 `istari.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_scroll/istari.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, aged, substantial |

**Palette**

| Role | Hex |
|------|-----|
| Parchment | `#d8c890` — aged warm parchment |
| Scroll ends | `#b8a870` — darker aged brown |
| Roll shadow | `#907840` — deep parchment shadow |
| Text/ink | `#284870` — deep blue ink |
| Tie/ribbon | `#884820` — worn brown leather cord |

**Visual Brief**

A **thicker, more substantial scroll** than the Elven version — the rolls at top and bottom are visibly wider (2 pixels). The parchment is the warm yellowed tone of centuries-old vellum. The ink marks on the body are deep blue, denser and more numerous than the Elven scroll, suggesting detailed runic content. A **brown leather cord** ties the middle, rougher and more practical than the gold Elven ribbon. One end of the scroll might be very slightly **unrolled** — 2–3 pixels of the end curling away from the body — to suggest urgency or recent use.

---

### 3.3 `shadow.png` ⬜

| Property | Value |
|----------|-------|
| **Path** | `src/main/resources/assets/lotrk/textures/item/spell_scroll/shadow.png` |
| **Dimensions** | 16 × 16 px |
| **Style** | Minecraft pixel art, dark, unsettling |

**Palette**

| Role | Hex |
|------|-----|
| Parchment | `#c0b090` — normal parchment, slightly desaturated |
| Scroll ends | `#483020` — very dark brown, almost black |
| Roll shadow | `#201808` — near-black shadow |
| Text/ink | `#800010` — dark blood-red |
| Stain/burn | `#301008` — near-black scorch |
| Tie/cord | `#180c10` — black cord |

**Visual Brief**

A scroll that looks **partially corrupted**. The parchment starts as a normal colour but around the edges of the icon, single-pixel **dark stain or scorch marks** creep inward from the corners — as if the darkness of the spell is slowly consuming the material it's written on. The roll ends are very dark brown, nearly black, as if burned or darkened by the magic within. The ink is dark red — not bright blood, but the dried, almost-black red of something old and wrong. A **black cord** ties the middle rather than a ribbon. The overall icon should feel like something you **shouldn't pick up**.

---

## Summary Checklist

### Spell Icons (64 × 64)
- [ ] `assets/lotrk/textures/spell/elven_mending.png`
- [ ] `assets/lotrk/textures/spell/elven_light.png`
- [ ] `assets/lotrk/textures/spell/istari_blast.png`
- [ ] `assets/lotrk/textures/spell/shadow_bolt.png`

### Spell Book Items (16 × 16)
- [ ] `assets/lotrk/textures/item/spell_book/elven.png`
- [ ] `assets/lotrk/textures/item/spell_book/istari.png`
- [ ] `assets/lotrk/textures/item/spell_book/shadow.png`

### Spell Scroll Items (16 × 16)
- [ ] `assets/lotrk/textures/item/spell_scroll/elven.png`
- [ ] `assets/lotrk/textures/item/spell_scroll/istari.png`
- [ ] `assets/lotrk/textures/item/spell_scroll/shadow.png`

---

## Notes for the Design Agent

- All pixel art (16 × 16) must be **hard-edge, no anti-aliasing, no transparency blur**. Transparency (alpha) is allowed for irregular item silhouettes but edges must be crisp.
- Spell icons (64 × 64) may use soft blending and glow effects — they are closer to painted icons than pixel art. Use a dark background since SpellEngine renders them on the HUD over the game world.
- Export as **PNG with alpha channel** (RGBA). No JPG.
- Do not include any text or labels in any texture — in-game names come from the language file.
- When in doubt, err toward **darker and more mysterious** over bright and colourful. This is Middle-earth, not a generic fantasy setting.
- The three schools must be **visually distinct at a glance**: Elven = silver-green, Istari = blue-gold-white, Shadow = black-red-purple.