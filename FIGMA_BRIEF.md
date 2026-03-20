# Shadow Strike — Figma AI Design Brief

---

## 1. Art Style & Color Palette

**Art Style:** Flat-design minimalism with neon accents and subtle geometric patterns. The visual language combines clean vector shapes with glowing light effects to evoke a modern ninja aesthetic merged with cyberpunk energy. All environments use layered depth through shadows and semi-transparent overlays rather than realistic rendering.

**Primary Color Palette:**
- Deep Void Black: #0A0E27 (dominant background)
- Neon Cyan: #00E5FF (primary accent, beam highlights, active UI)
- Deep Crimson: #C41E3A (secondary accent, danger/combo alerts)
- Charcoal Grey: #2A2E42 (panels, cards, neutral surfaces)

**Accent Colors:**
- Electric Gold: #FFD700 (scrolls, rewards, premium elements)
- Soft White: #F0F0F0 (text, secondary UI)

**Typography Mood:** Bold, geometric sans-serif (weight: 700 for headings, 600 for UI labels, 400 for body text). Futuristic but readable. Font family suggestion: "Roboto" or "Inter" with tight letter-spacing for impact.

---

## 2. App Icon — icon_512.png (512×512px)

**Background:** Radial gradient from #0A0E27 (center) to #1A1E3F (edges), creating depth inward toward a glowing core.

**Central Symbol:** A stylized ninja silhouette (full-body, mid-dash pose, left leg forward) rendered in solid #F0F0F0. The ninja figure is overlaid with three horizontal neon cyan beams (#00E5FF) passing through or behind the body at different heights, creating the visual metaphor of active dodging. The beams have a 4px glow blur effect (color: #00E5FF, opacity 80%) extending outward.

**Depth Effects:** 
- Inner shadow around the ninja silhouette (blur: 8px, offset: 0, 2px downward, color: #000000, opacity 40%) for dimensional separation from the background.
- Outer glow behind the entire composition (blur: 20px, color: #00E5FF, opacity 30%) to suggest energy radiating from the scene.
- Subtle radial texture overlay (noise, opacity 5%) for grittiness without obscuring clarity.

**Safe Zone:** Main ninja + beam composition contained within central 400×400px area; rounded corner safe zone (iOS/Android) respected.

**Overall Mood:** Energetic, dangerous, responsive—instantly communicates "fast swipe-dodge game" through dynamic pose and beam imagery.

---

## 3. UI Screens (480×854 portrait)

### **MainMenuScreen**

**A) BACKGROUND IMAGE:**

Full-screen vertical gradient from #0A0E27 (top) to #1A1E3F (bottom), creating atmospheric depth. Three horizontal glowing bars (height: 2px, color: #00E5FF, opacity 60%) float at Y=120px, 400px, and 720px as decorative dividers; each bar has a 6px blur glow. A large empty rounded-rectangle panel (8px corner radius, border: 2px solid #2A2E42, fill: transparent, dimensions: 360×280px, centered at X=240px, top-Y=180px) serves as the visual anchor for the main menu options. Inside this panel frame, add two smaller empty decorative card shapes (120×60px, border: 1px solid #00E5FF, fill: transparent, stacked vertically at Y=200px and Y=280px, centered) suggesting button zones. Bottom third features a subtle geometric pattern: 4–5 faint triangular shapes (#C41E3A, opacity 15%) scattered at Y=650–850px to add visual interest without clutter. Ambient particle effect: 6–8 small circles (diameter: 3–8px, color: #00E5FF, opacity 20%) scattered across the screen, stationary.

**B) BUTTON LAYOUT:**

```
Game Title (Shadow Strike) | top-Y=100px | x=centered | size=340x50
Main Menu Panel (visual frame, code renders buttons inside):
  PLAY BUTTON | top-Y=220px | x=centered | size=280x56
  SHOP BUTTON | top-Y=300px | x=centered | size=280x56
  LEADERBOARD BUTTON | top-Y=380px | x=centered | size=280x56
  HOW TO PLAY BUTTON | top-Y=460px | x=centered | size=280x56
  SETTINGS BUTTON | top-Y=540px | x=centered | size=280x56
Scroll Count Display (top-right) | top-Y=30px | x=right@20px | size=100x30
Version Text | bottom-Y=30px | x=centered | size=200x20
```

---

### **DojoSelectScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top 40%) to #2A2E42 (middle) to #0A0E27 (bottom 40%), with a subtle radial spotlight effect (center: X=240, Y=300; radius 300px, color: #00E5FF, opacity 8%) to draw focus to the center dojo selection area. Three large empty rounded-rectangle cards (dimensions: 340×140px, border: 2px solid #00E5FF, fill: transparent, 8px corner radius) stacked vertically with 20px spacing (first card top-Y=150px, centered at X=70–410px). Each card has a subtle inner semi-transparent panel (height: 40px, border-top: 1px solid #C41E3A, positioned at card top) suggesting the dojo name zone. Decorative accent: thin vertical line dividers (#2A2E42, height: 100px) flanking the card stack at X=30px and X=450px. Small floating geometric shapes (diamonds, 8×8px, color: #FFD700, opacity 20%) scattered in corners to add premium feel. Faint grid pattern overlay (opacity: 3%, color: #00E5FF) across entire background for tech aesthetic.

**B) BUTTON LAYOUT:**

```
BACK BUTTON | top-Y=20px | x=left@20px | size=100x44
Select a Dojo (heading text) | top-Y=80px | x=centered | size=300x40
DOJO CARD 1 (Bamboo Maze) | top-Y=150px | x=centered | size=340x140
  Dojo Name Text | inside card, top-Y=160px | x=centered | size=300x30
  Difficulty Badge (Easy) | inside card, bottom-Y=155px | x=left@20px | size=80x24
  SELECT BUTTON | inside card, bottom-Y=155px | x=right@20px | size=100x32
DOJO CARD 2 (Shadow Sanctum) | top-Y=320px | x=centered | size=340x140
  Dojo Name Text | inside card, top-Y=330px | x=centered | size=300x30
  Difficulty Badge (Medium) | inside card, bottom-Y=325px | x=left@20px | size=80x24
  SELECT BUTTON | inside card, bottom-Y=325px | x=right@20px | size=100x32
DOJO CARD 3 (Void Chamber) | top-Y=490px | x=centered | size=340x140
  Dojo Name Text | inside card, top-Y=500px | x=centered | size=300x30
  Difficulty Badge (Hard) | inside card, bottom-Y=495px | x=left@20px | size=80x24
  SELECT BUTTON | inside card, bottom-Y=495px | x=right@20px | size=100x32
```

---

### **BambooMazeScreen** (Gameplay)

**A) BACKGROUND IMAGE:**

Dark dojo interior with vertical bamboo stalk silhouettes (semi-transparent, #2A2E42, opacity 40%) positioned at X=20px, X=150px, X=330px, X=460px running full height. Background gradient: #0A0E27 top to #1A1E3F bottom. Four horizontal glowing beams (height: 3px, color: #00E5FF, opacity 80%, blur: 4px) positioned at Y=200px, 350px, 500px, 700px—these are STATIC VISUAL ELEMENTS representing the beam pattern environment (actual beam collision logic handled in-engine). Floor silhouette at bottom (Y=750px): dark geometric triangle shapes (#1A1E3F, opacity 60%) suggesting a dojo mat edge. Decorative corner accents: small semi-transparent circles (diameter: 40–60px, color: #C41E3A, opacity 10%) at all four corners as environmental vignetting. Subtle animated particle effect suggestion: faint horizontal streaks (#00E5FF, opacity 5%) moving left-to-right, implying motion.

**B) BUTTON LAYOUT:**

```
PAUSE BUTTON | top-Y=20px | x=right@20px | size=50x50
SCORE DISPLAY | top-Y=30px | x=left@20px | size=150x40
COMBO COUNTER | top-Y=30px | x=centered | size=200x40
NINJA PLAYER CHARACTER (rendering zone) | center-Y=427px | x=centered | size=60x100
Health/Lives Indicator | bottom-Y=80px | x=centered | size=140x30
SCROLLS EARNED (session counter) | bottom-Y=30px | x=centered | size=180x40
```

---

### **ShadowSanctumScreen** (Gameplay)

**A) BACKGROUND IMAGE:**

Medium-difficulty dojo with multi-directional beam patterns. Background gradient: #0A0E27 to #2A2E42 (darker, more intense than Bamboo). Four vertical glowing beams (width: 3px, color: #00E5FF, opacity 80%) positioned at X=80px, X=200px, X=320px, X=420px spanning full height (creating vertical dodge lanes). Two additional horizontal beams (height: 3px, color: #C41E3A, opacity 70%) at Y=250px and Y=600px crossing the vertical lanes, creating intersection hazards. Wall pattern: alternating semi-transparent rectangular panels (#2A2E42, opacity 35%, height: 100px) at Y=0–100px and Y=750–854px suggesting sanctuary architecture. Ambient effect: scattered triangular shapes (#00E5FF, opacity 8%) positioned irregularly as decorative geometric elements. Central glow area: faint radial gradient (center X=240, Y=427, color: #C41E3A, opacity 5%) to add warmth/danger.

**B) BUTTON LAYOUT:**

```
PAUSE BUTTON | top-Y=20px | x=right@20px | size=50x50
SCORE DISPLAY | top-Y=30px | x=left@20px | size=150x40
COMBO COUNTER | top-Y=30px | x=centered | size=200x40
NINJA PLAYER CHARACTER (rendering zone) | center-Y=427px | x=centered | size=60x100
Health/Lives Indicator | bottom-Y=80px | x=centered | size=140x30
SCROLLS EARNED (session counter) | bottom-Y=30px | x=centered | size=180x40
```

---

### **VoidChamberScreen** (Gameplay)

**A) BACKGROUND IMAGE:**

Hard-difficulty dojo with chaotic, overlapping beam patterns. Background gradient: near-black #0A0E27 (top) to deep purple-black #1A0A2E (bottom), creating ominous atmosphere. Eight glowing beams in mixed orientations: four vertical (#00E5FF, X=60px, 180px, 300px, 420px) and four horizontal (#C41E3A, Y=180px, 350px, 550px, 720px) creating complex intersection grid. All beams: width/height 3px, opacity 85%, blur 5px. Overlapping semi-transparent circles (diameter: 100–200px, color: #C41E3A, opacity 12%) positioned at random intervals across screen, creating "void" void zones of danger. Dense geometric texture overlay: 15–20 small diamond shapes (#FFD700, opacity 5%) scattered throughout, suggesting chaotic energy. Pulsing vignette effect: dark circular fade from edges inward (#0A0E27, opacity 80% at edges, 0% at center) applied as overlay. Particle effect: faint erratic white dots (#F0F0F0, opacity 15%, size: 1–2px) scattered as electrical static.

**B) BUTTON LAYOUT:**

```
PAUSE BUTTON | top-Y=20px | x=right@20px | size=50x50
SCORE DISPLAY | top-Y=30px | x=left@20px | size=150x40
COMBO COUNTER | top-Y=30px | x=centered | size=200x40
NINJA PLAYER CHARACTER (rendering zone) | center-Y=427px | x=centered | size=60x100
Health/Lives Indicator | bottom-Y=80px | x=centered | size=140x30
SCROLLS EARNED (session counter) | bottom-Y=30px | x=centered | size=180x40
```

---

### **GameOverScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top) to #1A1E3F (bottom) with a large semi-transparent overlay panel (dimensions: 380×500px, border: 3px solid #C41E3A, fill: #0A0E27 with 80% opacity, 12px corner radius, centered at X=50–430px, top-Y=120px). Inside the panel, create three decorative horizontal dividing lines (height: 1px, color: #00E5FF, opacity 40%) at Y=200px, Y=320px, Y=420px, spanning full panel width, to visually segment score/combo/scrolls zones. Bottom section of panel (Y=420–480px): empty rounded-rectangle shape (height: 50px, border: 1px solid #FFD700, fill: transparent) centered within panel, suggesting button zone. Small accent shapes: two vertical bars (#FFD700, width: 2px, height: 60px, opacity 30%) flanking the score panel at X=40px and X=440px. Ambient glow: subtle radial highlight at panel center (color: #00E5FF, blur: 30px, opacity 8%).

**B) BUTTON LAYOUT:**

```
GAME OVER (heading text, large) | top-Y=140px | x=centered | size=300x50
Final Score Label + Value | top-Y=220px | x=centered | size=280x40
Combo Achieved Label + Value | top-Y=280px | x=centered | size=280x40
Scrolls Earned Label + Value | top-Y=340px | x=centered | size=280x40
Dojo Name (completed) | top-Y=400px | x=centered | size=260x30
RESTART BUTTON | top-Y=620px | x=centered | size=280x56
BACK TO MENU BUTTON | top-Y=700px | x=centered | size=280x56
```

---

### **LeaderboardScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top) to #1A1E3F (bottom). Large empty rounded-rectangle panel (dimensions: 360×650px, border: 2px solid #00E5FF, fill: transparent, 8px corner radius, centered at X=60–420px, top-Y=100px) serving as the leaderboard card frame. Inside panel, create 10 thin horizontal dividing lines (height: 1px, color: #2A2E42, opacity 50%) spaced evenly (approximately every 64px from Y=130px to Y=730px) to visually segment rank rows. Header zone above panel (Y=100–130px): semi-transparent bar (#2A2E42, height: 30px, opacity 60%, border-bottom: 2px solid #00E5FF) spanning panel width, creating visual hierarchy. Decorative accents: small trophy silhouettes (#FFD700, opacity 20%) at X=80px and X=400px, Y=80px, flanking the heading. Bottom zone outside panel: empty rounded-rectangle button area (height: 50px, border: 1px solid #C41E3A, fill: transparent, centered, Y=800px) suggesting action button zone.

**B) BUTTON LAYOUT:**

```
BACK BUTTON | top-Y=20px | x=left@20px | size=100x44
LEADERBOARD (heading text) | top-Y=110px | x=centered | size=300x30
Leaderboard Panel (visual frame for 10 rows):
  [Row 1] RANK 1 Label + Player Name + Score | top-Y=140px | x=left@80px | size=300x60
  [Row 2] RANK 2 Label + Player Name + Score | top-Y=205px | x=left@80px | size=300x60
  [Row 3] RANK 3 Label + Player Name + Score | top-Y=270px | x=left@80px | size=300x60
  [Row 4] RANK 4 Label + Player Name + Score | top-Y=335px | x=left@80px | size=300x60
  [Row 5] RANK 5 Label + Player Name + Score | top-Y=400px | x=left@80px | size=300x60
  [Row 6] RANK 6 Label + Player Name + Score | top-Y=465px | x=left@80px | size=300x60
  [Row 7] RANK 7 Label + Player Name + Score | top-Y=530px | x=left@80px | size=300x60
  [Row 8] RANK 8 Label + Player Name + Score | top-Y=595px | x=left@80px | size=300x60
  [Row 9] RANK 9 Label + Player Name + Score | top-Y=660px | x=left@80px | size=300x60
  [Row 10] RANK 10 Label + Player Name + Score | top-Y=725px | x=left@80px | size=300x60
REFRESH BUTTON | top-Y=810px | x=centered | size=280x56
```

---

### **ShopScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top) to #2A2E42 (bottom). Six empty rounded-rectangle card frames (dimensions: 160×200px, border: 2px solid #FFD700, fill: transparent, 8px corner radius) arranged in a 2×3 grid layout (left column: X=50px, right column: X=270px; rows at Y=150px, 380px, 610px). Each card has a decorative inner section at top (height: 100px, border-bottom: 1px solid #FFD700, opacity 40%, fill: transparent) suggesting the ninja skin visual area, and bottom section (height: 100px) for price/purchase button zone. Small scroll icon placeholders (diameter: 20px, color: #FFD700, opacity 30%) positioned at bottom-right of each card (Y=320px, 550px, 780px). Accent elements: thin vertical gold lines (#FFD700, width: 1px, height: 30px, opacity 20%) flanking the card grid at X=25px and X=445px. Ambient glow: subtle radial highlights (#FFD700, blur: 15px, opacity 5%) behind each card to suggest premium cosmetics.

**B) BUTTON LAYOUT:**

```
BACK BUTTON | top-Y=20px | x=left@20px | size=100x44
SHOP (heading text) | top-Y=70px | x=centered | size=300x40
Current Scrolls Display | top-Y=30px | x=right@20px | size=140x40
NINJA SKIN CARD 1 (Bamboo Warrior) | top-Y=150px | x=left@50px | size=160x200
  Skin Name Label | inside card, top-Y=260px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=290px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
NINJA SKIN CARD 2 (Shadow Master) | top-Y=150px | x=left@270px | size=160x200
  Skin Name Label | inside card, top-Y=260px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=290px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
NINJA SKIN CARD 3 (Void Phantom) | top-Y=380px | x=left@50px | size=160x200
  Skin Name Label | inside card, top-Y=490px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=520px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
NINJA SKIN CARD 4 (Neon Striker) | top-Y=380px | x=left@270px | size=160x200
  Skin Name Label | inside card, top-Y=490px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=520px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
NINJA SKIN CARD 5 (Golden Sage) | top-Y=610px | x=left@50px | size=160x200
  Skin Name Label | inside card, top-Y=720px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=750px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
NINJA SKIN CARD 6 (Crimson Blade) | top-Y=610px | x=left@270px | size=160x200
  Skin Name Label | inside card, top-Y=720px | x=centered | size=140x20
  Price (Scrolls) | inside card, top-Y=750px | x=centered | size=100x20
  BUY/OWNED BUTTON | inside card, bottom-Y=20px | x=centered | size=130x40
```

---

### **SettingsScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top) to #1A1E3F (bottom). Two large empty rounded-rectangle panels (dimensions: 360×200px each, border: 2px solid #2A2E42, fill: transparent, 8px corner radius, centered at X=60–420px, spaced vertically at top-Y=130px and top-Y=360px) serving as settings category frames. Between panels, add decorative dividing line (height: 2px, color: #00E5FF, opacity 30%, Y=340px). Each panel contains three thin horizontal dividers (height: 1px, color: #2A2E42, opacity 40%) at Y=170px, 210px, 250px (top panel) and Y=400px, 440px, 480px (bottom panel), suggesting individual toggle/slider zones. Bottom third (Y=580–854px): empty rounded-rectangle button area (height: 50px, border: 1px solid #C41E3A, fill: transparent, centered at Y=750px) for action button zone. Accent elements: small semi-transparent circles (#FFD700, diameter: 40px, opacity 8%) at corners (top-left, bottom-right) for premium feel.

**B) BUTTON LAYOUT:**

```
BACK BUTTON | top-Y=20px | x=left@20px | size=100x44
SETTINGS (heading text) | top-Y=80px | x=centered | size=300x40
[AUDIO SETTINGS PANEL]
  Sound Effects Toggle Label + Toggle | top-Y=160px | x=left@80px | size=220x30
  Music Toggle Label + Toggle | top-Y=200px | x=left@80px | size=220x30
  Volume Slider Label + Slider | top-Y=240px | x=left@80px | size=220x30
[GAMEPLAY SETTINGS PANEL]
  Difficulty Modifier Label + Dropdown | top-Y=390px | x=left@80px | size=220x30
  Vibration Feedback Toggle Label + Toggle | top-Y=430px | x=left@80px | size=220x30
  Display FPS Counter Toggle Label + Toggle | top-Y=470px | x=left@80px | size=220x30
CREDITS BUTTON | top-Y=750px | x=centered | size=280x56
```

---

### **HowToPlayScreen**

**A) BACKGROUND IMAGE:**

Full-screen gradient from #0A0E27 (top 30%) to #1A1E3F (middle) to #0A0E27 (bottom 30%), creating atmospheric focus on center. Five empty rounded-rectangle cards (dimensions: 360×140px each, border: 2px solid #00E5FF, fill: transparent, 8px corner radius, centered at X=60–420px, stacked vertically with 20px spacing, starting at top-Y=120px) serving as tutorial section frames. Each card contains a thin horizontal dividing line (height: 1px, color: #00E5FF, opacity 30%) at Y=165px, 245px, 325px, 405px, 485px, separating title zone from content zone. Decorative accent: small numbered circles (#FFD700, diameter: 30px, opacity 25%) positioned at left edge of each card (X=40px) suggesting step progression. Ambient glow: subtle radial highlights (#00E5FF, blur: 20px, opacity 6%) centered behind each card. Bottom zone: empty rounded-rectangle button area (height: 50px, border: 1px solid #C41E3A, fill: transparent, centered, Y=800px).

**B) BUTTON LAYOUT:**

```
BACK BUTTON | top-Y=20px | x=left@20px | size=100x44
HOW TO PLAY (heading text) | top-Y=80px | x=centered | size=300x40
[TUTORIAL CARD 1 - SWIPE MECHANIC]
  Heading (Swipe to Dodge) | top-Y=130px | x=centered | size=300x20
  Description Text | top-Y=160px | x=left@80px | size=260x80
[TUTORIAL CARD 2 - DODGE MECHANICS]
  Heading (Avoid the Beams) | top-Y=280px | x=centered | size=300x20
  Description Text | top-Y=310px | x=left@80px | size=260x80
[TUTORIAL CARD 3 - COMBO SYSTEM]
  Heading (Build Your Combo) | top-Y=430px | x=centered | size=300x20
  Description Text | top-Y=460px | x=left@80px | size=260x80
[TUTORIAL CARD 4 - SCORING]
  Heading (Earn Scrolls) | top-Y=580px | x=centered | size=300x20
  Description Text | top-Y=610px | x=left@80px | size=260x80
[TUTORIAL CARD 5 - SHOP]
  Heading (Customize Your Ninja) | top-Y=730px | x=centered | size=300x20
  Description Text | top-Y=760px | x=left@80px | size=260x80
GOT IT BUTTON | top-Y=800px | x=centered | size=280x56
```

---

## 4. Export Checklist

- icon_512.png (512×512px)
- ui/main_menu.png (480×854px)
- ui/dojo_select.png (480×854px)
- ui/bamboo_maze_gameplay.png (480×854px)
- ui/shadow_sanctum_gameplay.png (480×854px)
- ui/void_chamber_gameplay.png (480×854px)
- ui/game_over.png (480×854px)
- ui/leaderboard.png (480×854px)
- ui/shop.png (480×854px)
- ui/settings.png (480×854px)
- ui/how_to_play.png (480×854px)

---

**END OF DESIGN BRIEF**
