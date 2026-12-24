# FLAMES – Java DSA Project

A small, interactive Java 21 console application that turns two names into a **FLAMES** result. It combines beginner-friendly array and loop practice with a Romantic Neon terminal interface.

> Enter two alphabetic names, cancel shared character occurrences one at a time, then follow the circular FLAMES elimination to the final category.

## Project overview

This project was built as a Java DSA hackathon exercise. It takes two names, normalizes and validates them, matches common character occurrences, counts what remains, and uses that count in the FLAMES elimination process. The console supports ANSI color and decorative Unicode when detected, with plain-text fallbacks for redirected or limited terminals.

### Objectives

- Practice core Java and array-based problem solving.
- Make name normalization and one-to-one character cancellation easy to follow.
- Implement circular elimination with array shifting and index arithmetic.
- Present the result in an interactive terminal application.

## Features

- Case-insensitive name processing; whitespace is removed during normalization.
- Validation for empty names and characters other than alphabetic letters.
- One-to-one matching for repeated characters, preserving unmatched character order.
- Per-name and combined remaining-character counts.
- Circular FLAMES elimination with an elimination-order display.
- Romantic Neon ANSI colors, welcome and result banners, and short animations.
- Replay support (`Y/y` and `N/n`) and clean end-of-input handling.
- Animation and terminal-format options for compatibility.

## Technologies

| Technology | Use |
|---|---|
| Java 21 | Language and runtime |
| Core Java | `Scanner`, arrays, loops, strings, and console output; no external libraries |
| Visual Studio Code | Project editing environment |
| Windows Terminal | Suggested terminal for the colored console experience |

## DSA concepts

- **Strings:** normalize and validate each entered name.
- **Character arrays:** convert normalized names and collect matched or remaining characters.
- **Boolean arrays:** mark matched positions in each name.
- **Nested loops:** compare characters and prevent a character occurrence from being reused.
- **Character matching:** cancel one matching occurrence from each name at a time.
- **Array traversal and shifting:** collect unmatched characters and remove eliminated FLAMES letters.
- **Circular traversal:** use modulo arithmetic to wrap the elimination index.

## How the FLAMES calculation works

The application starts with the letters `F`, `L`, `A`, `M`, `E`, and `S`. It counts through the active letters using the combined number of unmatched characters, removes the letter at the final counted position, shifts the remaining array elements, and resumes at the element that moved into the removed position. This repeats until one letter remains.

| Letter | Category |
|:---:|---|
| F | Friends |
| L | Love |
| A | Affection |
| M | Marriage |
| E | Enemy |
| S | Siblings |

If both names cancel completely, the combined count is zero. The application displays a message and skips elimination, so no category is shown.

## Project structure

```text
FLAMES-DSA-Hackathon/
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   ├── NameProcessor.java
│   ├── FlamesCalculator.java
│   └── TerminalStyle.java
├── screenshots/       # Empty; manual screenshot destinations are listed below
├── out/               # Compiled .class files; ignored by Git
└── .dist/             # Presently empty
```

### Source files

| File | Responsibility |
|---|---|
| `src/Main.java` | Welcome screen, name prompts, validation retries, matching/count display, elimination animation, result screen, replay, and exit flow. |
| `src/NameProcessor.java` | Name normalization and validation, character-array conversion, one-to-one matching, and unmatched-character results. |
| `src/FlamesCalculator.java` | Combined remaining-character count, circular FLAMES elimination, elimination-order result, and category mapping. |
| `src/TerminalStyle.java` | Central ANSI color constants, ANSI/Unicode support detection, and ASCII fallback for decorative glyphs. |

## Requirements

- JDK 21 installed and available on `PATH` (`javac` and `java`).
- A command-line terminal. Windows Terminal is suggested for the intended colors and animation.
- No third-party dependencies or build tool are required.

## Compile and run

Run these commands from the project root:

```powershell
javac -d out src\*.java
java -cp out Main
```

To run without animation delays:

```powershell
java -Dflames.animations=false -cp out Main
```

ANSI and Unicode output can also be forced on or off with `-Dflames.ansi=true|false` and `-Dflames.unicode=true|false`. By default, the application uses terminal detection and falls back to plain ASCII decoration when support is not detected.

## Sample run

Example input: `Alice` and `Charlie`. The display below is shortened to show the calculation and result; the application also prints its welcome, prompts, and elimination animation.

```text
First normalized name:  alice
Second normalized name: charlie
Matched characters: [a, l, i, c, e]
First remaining:  []
Second remaining: [h, r]
Combined remaining-character count: 2

Elimination order: [L, M, S, A, F]
* Your FLAMES connection is Enemy. <3
```

## Testing and validation

The project has been manually exercised during Phases 7 and 8. The reported checks covered:

- Normal, uppercase, lowercase, and space-separated names.
- Empty, whitespace-only, numeric, special-character, and mixed invalid names, including valid retries and end-of-input.
- Identical names, no shared characters, repeated characters, unequal lengths, and preservation of unmatched order.
- Zero remaining characters and rejection of zero or negative elimination counts.
- FLAMES counts `1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 15, 20`, compared with an independent reference implementation.
- Complete application rounds, replay choices, invalid replay input, zero-count behavior, and animation-enabled/disabled runs.
- JDK 21 compilation with `javac -d out src\*.java`.

These checks were manual and used temporary verification harnesses; a persistent automated test suite is not included in the project.

## Screenshots

The `screenshots/` folder currently contains no image files. Capture the following screens from the running application and save them at these relative paths before adding image embeds:

| Screenshot | Save as |
|---|---|
| Welcome banner and loading indicator | `screenshots/01-welcome.png` |
| First and second name prompts | `screenshots/02-name-input.png` |
| Normalized names and matched/remaining characters | `screenshots/03-matching-results.png` |
| FLAMES letters and elimination sequence | `screenshots/04-elimination.png` |
| Final surviving letter and category | `screenshots/05-final-result.png` |

No screenshots are included or represented as existing yet.

## Possible future enhancements

These are ideas only and are not part of the current implementation:

- Add a persistent automated test suite.
- Add an optional packaged executable or distribution instructions.
- Add more terminal themes or configurable color choices.

## Author and contributors

Created as a FLAMES Java DSA project
