---
name: Verdant
description: A native Compose banking demo based on the supplied reference.
colors:
  forest: "#105746"
  deep-forest: "#073F33"
  evergreen: "#1D6E57"
  green: "#36966B"
  mint: "#EFF7F0"
  pale-mint: "#F3F9F4"
  sage: "#B1CFC0"
  ink: "#13292D"
  muted: "#5F7478"
  background: "#FBFDFC"
  line: "#EDF1EF"
  gold: "#E5C17C"
typography:
  display-large: { fontFamily: Manrope, fontSize: 46sp, fontWeight: 800, lineHeight: 52sp }
  display-medium: { fontFamily: Manrope, fontSize: 40sp, fontWeight: 800, lineHeight: 48sp }
  display-small: { fontFamily: Manrope, fontSize: 36sp, fontWeight: 800, lineHeight: 44sp }
  headline-large: { fontFamily: Manrope, fontSize: 30sp, fontWeight: 700, lineHeight: 38sp }
  headline-medium: { fontFamily: Manrope, fontSize: 26sp, fontWeight: 700, lineHeight: 34sp }
  headline-small: { fontFamily: Manrope, fontSize: 23sp, fontWeight: 700, lineHeight: 31sp }
  title-large: { fontFamily: Manrope, fontSize: 20sp, fontWeight: 700, lineHeight: 28sp }
  title-medium: { fontFamily: Manrope, fontSize: 17sp, fontWeight: 700, lineHeight: 25sp }
  title-small: { fontFamily: Manrope, fontSize: 14sp, fontWeight: 700, lineHeight: 22sp }
  body-large: { fontFamily: Manrope, fontSize: 15sp, fontWeight: 500, lineHeight: 24sp }
  body-medium: { fontFamily: Manrope, fontSize: 13sp, fontWeight: 500, lineHeight: 21sp }
  body-small: { fontFamily: Manrope, fontSize: 11sp, fontWeight: 500, lineHeight: 18sp }
  label-large: { fontFamily: Manrope, fontSize: 15sp, fontWeight: 700, lineHeight: 23sp }
  label-medium: { fontFamily: Manrope, fontSize: 12sp, fontWeight: 600, lineHeight: 19sp }
  label-small: { fontFamily: Manrope, fontSize: 10sp, fontWeight: 600, lineHeight: 16sp }
rounded: { small: 12dp, medium: 20dp, large: 24dp, extra-large: 28dp, pill: 100% }
spacing: { tight: 8dp, item: 12dp, section: 22dp, screen: 22dp }
components:
  button-primary: { backgroundColor: "{colors.forest}", textColor: "#FFFFFF", rounded: "{rounded.pill}", typography: "{typography.label-large}", height: 56dp }
  input: { textColor: "{colors.ink}", rounded: "{rounded.medium}" }
  navigation: { backgroundColor: "#FFFFFF", textColor: "{colors.forest}", typography: "{typography.label-small}", height: 78dp }
  analytics-tab: { backgroundColor: "{colors.mint}", textColor: "{colors.forest}", rounded: "{rounded.pill}", typography: "{typography.label-medium}", height: 48dp }
  balance-card: { backgroundColor: "{colors.forest}", textColor: "#FFFFFF", rounded: "{rounded.large}", height: 156dp }
---

## Overview
**Creative North Star: "Your Money, Better Days"**
Preserve the supplied reference's white space, forest green, mint surfaces, leaf motif, wallet artwork, and clear financial hierarchy. All content is illustrative. The Android adaptation uses native Back, window insets, Material sheets, and scrolling.

## Colors
Use `VerdantColors` and Material color roles. Muted text meets 4.5:1 on both background and mint; the green onboarding headline meets the 3:1 large-text threshold. Retain the reference's light presentation.

## Typography
`ui/theme/Theme.kt` is authoritative. Manrope uses actual variable-font weight settings for 400, 500, 600, 700, and 800. The user requested stronger weights: displays use 800, headings and titles 700, body 500, and labels 600–700. Transaction names use 600 and amounts 700. Shared text tracking is −0.2sp.

## Layout
Phone screens use 22dp side margins; onboarding uses 25dp. Bottom navigation is 78dp with a central 60dp transfer action. At 700dp window width, navigation becomes a rail and content is centered within 540dp. Apply safe drawing and keyboard insets; keep dashboard and analytics scrollable.

## Elevation & Depth
Favor white and mint tonal surfaces. The primary transfer action has zero elevation. The balance card uses a restrained forest gradient and Canvas sparkline; avoid decorative shadows.

## Shapes
Use the shared 12/20/24/28dp shape scale. Primary buttons, compact action surfaces, and analytics segments use pill shapes. Avatars and merchant marks are circular.

## Components
Reuse `PrimaryButton`, `RoundIconButton`, `SectionHeading`, and `TransactionRow`. Navigation and analytics filters expose selected state; switches expose visible labels. Keep chart tooltips independent of narrow bar widths. Use Material Icons and the bundled wallet asset. The sidecar's HTML snippets are documentation-panel illustrations only; the app remains entirely Compose.

## Do's and Don'ts
Preserve the reference composition, use placeholder data honestly, keep native Back working, and honor font scaling. Do not replace the palette with dynamic color, introduce backend requirements, or claim financial activity is real. Build and lint passed; the final Analytics typography was inspected on the connected Samsung phone. Automated device tests were compiled but were not run.
