# Video demo notes (~2–4 min)

## 1. System (20–30 sec)

- Assignment 5: five language detectors (integer, float, binary, email, password)
- Not regex — each detector is a state machine
- Public API is just `matches(String): Boolean`

## 2. UML (45–60 sec)

- Open `Assignment5_UML.svg` (or `.puml`)
- Point out: detector = **Context**, `State` interface, concrete state `object`s
- Mention Template Method: `StateMachineDetector.matches()` skeleton + hooks
- Quickly flash the five `*_State_Diagram` files

## 3. Code walk (45–60 sec)

- Open `StateMachineDetector` — show one-character `substring` loop
- Open password package: `PasswordDetector.preValidate` (length) + a couple of password states
- Grep or scroll: no `Regex` / `toInt` in `src/main`

## 4. Tests (20–30 sec)

```bash
./gradlew test
```

Show BUILD SUCCESSFUL / all tests green.
