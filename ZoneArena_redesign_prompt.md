# Zone Arena redesign prompt

Paste this into Claude Code from the FocusApp folder. Set DIRECTION first.

DIRECTION = [A Arena | B Calm dial | C Study squad]

## Goal
Redesign Zone Arena (study-focus app, Hinglish-friendly) so it feels native on both
Android and iPhone. The current app is Android only (Kotlin, Jetpack Compose, Firebase):
one scrolling Home screen of stacked buttons and no tab bar.

## Platform plan
- Move shared logic (points, ranks, streaks, rankings, study rules, data) to a Kotlin
  Multiplatform module. Keep Firebase data compatible with existing users.
- Android: Jetpack Compose with Material 3. iPhone: SwiftUI.
- Tabs on both: Focus, Study, Ranking, Groups. Blocked apps and permissions go in Settings,
  reached from the Focus tab.
- Android: top app bar, navigation bar, predictive back, edge to edge, ripple, bottom sheets.
- iPhone: large titles, tab bar, swipe back, system sheets, haptics, safe areas.

## Platform limits (design around these, do not fake them)
- iPhone apps cannot draw a floating timer over other apps. Use a Live Activity and
  Dynamic Island.
- iPhone app blocking needs Apple's Screen Time APIs (FamilyControls, ManagedSettings)
  and an entitlement Apple must approve. Ship the timer without blocking until then.
- Android keeps the overlay timer and Accessibility blocker. Explain each permission
  on its own screen before opening system settings.

## Design rules
- Follow DIRECTION for colour, type and layout.
- One main action per screen, in thumb reach. Touch targets at least 48dp / 44pt.
- Support large text, TalkBack, VoiceOver and reduced motion.
- Design loading, empty, offline and error states. No web-style outlined button stacks.
- Use any installed mobile and frontend design skills before writing UI.

## Work as a swarm
First write a short plan and the shared design tokens. Then run parallel subagents:
1. Shared logic and tests
2. Android UI
3. iPhone UI
4. Review: accessibility, platform conventions, feature parity with the README
Give each agent its own folders so they do not edit the same files. Integrate, build,
run tests, and report what could not be verified (iPhone builds need macOS and Xcode).

## Done when
Every feature in README.md still works on Android, the iPhone app has all features the
platform allows, and both build without errors.
