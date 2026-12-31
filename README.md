# 🧮 Java Calculator App

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-007396?style=flat-square)
![BigDecimal](https://img.shields.io/badge/math-BigDecimal-blueviolet?style=flat-square)
![No build tool](https://img.shields.io/badge/build_tool-not_needed-lightgrey?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

**Java Calculator App** is a small desktop calculator written in plain **Java Swing** — one source file, no libraries, no build tool. It shows the whole expression as you type (`12 + 3.5`), chains operations left to right, does **exact decimal math** with `BigDecimal` (`0.1 + 0.2 = 0.3`), and answers a division by zero with a clear message instead of crashing.

<p align="center"><img src="./screenshots/calculator.png" alt="Java Calculator App" width="360"></p>

## 📑 Table of Contents

- [Features](#-features)
- [Screenshots](#-screenshots)
- [How to Use](#-how-to-use)
- [Getting Started](#-getting-started)
- [Running the Tests](#-running-the-tests)
- [Project Structure](#-project-structure)
- [Tech Stack](#-tech-stack)
- [Contributing](#-contributing)
- [License](#-license)
- [Connect with Me](#-connect-with-me)

## ✨ Features

- ➕ **Four operations** — addition, subtraction, multiplication and division.
- 🔗 **Chained operations** — `2 + 3 * 4` is worked out step by step: `5 * 4 = 20`.
- 🎯 **Exact decimals** — `BigDecimal` arithmetic, so `0.1 + 0.2` is `0.3`, not `0.30000000000000004`.
- 🧹 **Clean results** — `12`, not `12.0`; very large results switch to scientific notation (`9.999999998E+19`).
- 👀 **Live expression display** — see the left operand, the operator and the number you are typing.
- 🔁 **Change your mind** — press another operator to replace the one you just chose (`5 + -` → `5 -`).
- ⬅️ **Backspace (`←`)** and **sign toggle (`±`)** for quick corrections.
- 🚫 **Safe division by zero** — shows *Cannot divide by zero*; the next digit starts a fresh calculation.
- 🔠 **Auto-fitting display** — the font shrinks so long numbers and messages stay readable.
- 🧪 **27 built-in checks** — a plain-Java test runner covers the edge cases above.

## 📸 Screenshots

| Start | Chained operations | Exact decimals | Division by zero |
| :---: | :---: | :---: | :---: |
| <img src="./screenshots/start.png" alt="Start" width="200"> | <img src="./screenshots/chained.png" alt="Chained operations" width="200"> | <img src="./screenshots/decimals.png" alt="Exact decimals" width="200"> | <img src="./screenshots/divzero.png" alt="Division by zero" width="200"> |
| **Result: 12 + 3.5 =** | **Test run** | | |
| <img src="./screenshots/result.png" alt="Result" width="200"> | <img src="./screenshots/tests.png" alt="Test run in the terminal" width="300"> | | |

All states side by side:

![All states](./screenshots/overview.png)

> The window images show the app's real Swing panel, painted by Java itself on a headless server and placed in a window frame; the terminal image is real `javac` / `java` output.

## 🧭 How to Use

| Key | What it does |
| --- | --- |
| `0`–`9` | Type a digit (up to 16 digits) |
| `.` | Decimal point (`.5` becomes `0.5`) |
| `+` `-` `*` `/` | Choose an operation; if one is pending, it is calculated first |
| `=` | Show the result; the next digit starts a new calculation, an operator continues from the result |
| `←` | Delete the last typed digit |
| `±` | Make the current number negative or positive |
| `C` | Clear everything |

Examples:

```text
1 2 + 3 =          → 15
2 + 3 * 4 =        → 20     (left to right)
0 . 1 + 0 . 2 =    → 0.3
6 * 7 = + 2 =      → 44     (keep going from a result)
7 / 0 =            → Cannot divide by zero
```

## 🚀 Getting Started

### Requirements

- **JDK 17 or newer** (tested on OpenJDK 21)
- A desktop session (Windows, macOS or Linux with a display) to open the window

### 1️⃣ Clone the repository

```bash
git clone https://github.com/Iqbolshoh/java-calculator-app.git
cd java-calculator-app
```

### 2️⃣ Compile

```bash
javac -d out src/Calculator.java
```

### 3️⃣ Run

```bash
java -cp out Calculator
```

Prefer an IDE? Open the folder in **IntelliJ IDEA** (the `.idea` project is included), **Eclipse** or **NetBeans** and run `Calculator.main`.

## 🧪 Running the Tests

`test/CalculatorTest.java` presses keys on the calculator exactly like a user would and checks the display — no JUnit, no window needed:

```bash
javac -d out src/Calculator.java test/CalculatorTest.java
java -cp out CalculatorTest
```

It prints `PASS`/`FAIL` for 27 cases (division by zero, decimals, chained and repeated operators, backspace, sign toggle, huge numbers) and exits with code `1` if any fails.

## 🗂 Project Structure

```text
java-calculator-app/
├── src/
│   └── Calculator.java       # Swing UI + calculator logic (BigDecimal)
├── test/
│   └── CalculatorTest.java   # plain-Java checks of the logic
├── screenshots/              # images used in this README
├── Calculator.iml, .idea/    # IntelliJ IDEA project files
├── LICENSE
└── README.md
```

## 🛠 Tech Stack

- ☕ **Java 17+** — switch expressions, `BigDecimal` with `MathContext.DECIMAL64` (16 significant digits)
- 🖼️ **Swing / AWT** — `JTextField` display, `GridBagLayout` keypad with a wide `0` key

## 🤝 Contributing

Contributions are welcome! Some ideas:

- keyboard input (digits, operators, `Enter`, `Backspace`, `Esc`);
- operator precedence (`2 + 3 * 4 = 14`) as an optional mode;
- percent, square root and memory keys (`M+`, `M-`, `MR`);
- a history panel of past calculations;
- a dark theme or FlatLaf look and feel.

1. Fork the repository.
2. Create a branch: `git checkout -b feature/my-idea`.
3. Commit your changes: `git commit -m "Add my idea"`.
4. Push the branch and open a pull request.

## 📄 License

This project is open-source and available under the [MIT License](./LICENSE).

## 📬 Connect with Me

💬 I love meeting new people and discussing tech, business, and creative ideas. Let's connect! You can reach me on these platforms:

<div align="center">

[![Website](https://img.shields.io/badge/Website-4285F4?style=for-the-badge&logo=googlechrome&logoColor=white)](https://iqbolshoh.uz)
[![Gmail](https://img.shields.io/badge/Gmail-EA4335?style=for-the-badge&logo=gmail&logoColor=white)](mailto:iilhomjonov777@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/iqbolshoh)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/iqbolshoh)
[![Telegram](https://img.shields.io/badge/Telegram-26A5E4?style=for-the-badge&logo=telegram&logoColor=white)](https://t.me/+998997799333)
[![WhatsApp](https://img.shields.io/badge/WhatsApp-25D366?style=for-the-badge&logo=whatsapp&logoColor=white)](https://wa.me/998997799333)
[![Instagram](https://img.shields.io/badge/Instagram-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://instagram.com/iqbolshoh.dev)
[![X](https://img.shields.io/badge/X-000000?style=for-the-badge&logo=x&logoColor=white)](https://x.com/iqbolshoh_dev)
[![YouTube](https://img.shields.io/badge/YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://www.youtube.com/@iqbolshoh_dev)

</div>
