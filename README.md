# Android Compose Review Skill

By Moaaz Mushtaha

Stop repeating the same Jetpack Compose review instructions. This project-level Claude Code skill checks a Kotlin screen for common accessibility and UI state issues and asks for findings with file and line references. It is a source review only: it does not instruct Claude to edit files, run builds or tests, or use external services.

## How it works

![Illustrated workflow: choose a Kotlin Compose screen, apply the checklist, and get findings with code locations and suggested fixes.](docs/skill-workflow.svg)

1. Point Claude Code at the Compose screen you want reviewed.
2. The skill tells Claude to read the source and consult the checklist when it encounters interactive icons or screen-local state.
3. For each finding, the skill asks for the rule ID, file and line, impact, and smallest useful fix. Uncertain findings should be marked as such.

## Install and use

1. Copy [`android-compose-review`](.claude/skills/android-compose-review) and its contents into your project's `.claude/skills/` folder. Keep the final path `.claude/skills/android-compose-review/SKILL.md`.
2. Open Claude Code in your project. If the skill does not appear after adding it during an active session, run `/reload-skills`.
3. Ask for a review of a Compose screen, or invoke the skill directly:

   ```text
   /android-compose-review path/to/YourScreen.kt
   ```

See the [Claude Code skills documentation](https://code.claude.com/docs/en/skills) for more about project skills and invocation.

## Try the example

Open Claude Code in this repository and run:

```text
/android-compose-review examples/ProfileScreen.kt
```

[`ProfileScreen.kt`](examples/ProfileScreen.kt) is a small demo fixture, not a standalone Android app. It includes two deliberate issues:

| Rule | What to look for in the demo |
| --- | --- |
| `CR-A11Y-01` | The pencil-only Edit action has no accessible name. A localized label can make its purpose clear to screen readers. |
| `CR-STATE-02` | The details panel should stay open across Activity recreation. Plain `remember` does not save that Boolean; `rememberSaveable` is the suggested fix. |

These are hand-written examples, not output from Claude Code.

## Repository contents

- [`SKILL.md`](.claude/skills/android-compose-review/SKILL.md): skill description and review instructions.
- [`references/checklist.md`](.claude/skills/android-compose-review/references/checklist.md): the two review rules.
- [`examples/ProfileScreen.kt`](examples/ProfileScreen.kt): Compose source with the two deliberate issues.
- [`docs/skill-workflow.svg`](docs/skill-workflow.svg): illustrated review workflow.

## Status

This skill was written and reviewed by hand. It has **not been run or tested in Claude Code**. Treat it as a starting point and verify the findings against your own code.
