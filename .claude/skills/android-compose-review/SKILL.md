---
name: android-compose-review
description: >
  Review Jetpack Compose screen source for accessibility, UI state,
  and lifecycle behavior. Use for Compose screen or Kotlin UI reviews.
---
Review the requested screen (manual target: $ARGUMENTS).

Read the target source. For an interactive icon or screen-local UI state,
read [the checklist](references/checklist.md) relative to this Skill folder.
Do not edit files, run builds or tests, or use external services.

Return "Compose review", then up to three evidence-backed findings.
For each: rule ID, file:line, impact, and minimal fix. Mark uncertainties.
End with "Source review only; no build or tests run."
Do not claim a file was read or a check was run unless it actually was.
