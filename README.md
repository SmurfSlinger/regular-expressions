# CS-5700 Assignment 5 — Regular Expression Detectors (State Pattern)

Boolean detectors for five languages, implemented with the **State Pattern** (not regex).

## Detectors

| Detector | Class |
|---|---|
| Integer | `IntegerDetector` |
| Floating point | `FloatingPointDetector` |
| Binary (starts/ends with 1) | `BinaryDetector` |
| Email (`part1@part2.part3`) | `EmailDetector` |
| Complex password | `PasswordDetector` |

Public API: `matches(input: String): Boolean`

## Run tests

```bash
./gradlew test
```

No application `main` is required — this is a library + unit tests project.

## Design

### State Pattern

- **Context:** each detector (`IntegerDetector`, …) via shared `StateMachineDetector`
- **State:** `State` interface (`next`, `isAccepting`)
- **Concrete States:** Kotlin `object`s (e.g. `IntegerDigitsState`, `PasswordBothNotLastSpecialState`)
- Transitions run on **one-character `String` tokens** (`input.substring(i, i + 1)`), not `Char`

### Template Method

`StateMachineDetector.matches()` is the fixed algorithm:

1. optional `preValidate`
2. `initialState()`
3. feed each one-character token through `state.next`
4. accept if final state `isAccepting()`

Hooks: `initialState()`, `preValidate()`.

### Password length

Length ≥ 8 is checked in `PasswordDetector.preValidate`, **not** counted inside the state machine (assignment requirement). The machine only tracks uppercase seen, special seen, and whether the last character was special.

### Constraints

Recognition does **not** use regex (`Regex`, `Pattern`/`Matcher`, `String.matches`, etc.) or numeric conversion (`parseInt`, `toInt`, `toLong`).

Character checks live in `CharacterClasses` using explicit token sets.

## Diagrams (project root)

- `Assignment5_UML.puml` / `.svg` — class diagram
- `Integer_State_Diagram.puml` / `.svg`
- `FloatingPoint_State_Diagram.puml` / `.svg`
- `Binary_State_Diagram.puml` / `.svg`
- `Email_State_Diagram.puml` / `.svg`
- `Password_State_Diagram.puml` / `.svg`

See also `VIDEO_DEMO_NOTES.md` for Canvas video talking points.
