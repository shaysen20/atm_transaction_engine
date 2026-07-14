# ATM Transaction State Engine - Core Java Blueprint

## 📋 Project Overview
This project simulates a secure bank Automated Teller Machine (ATM) core logic processor. By strictly separating user interactions from core financial mathematics, this application enforces the Single Responsibility Principle (SRP), leverages clean `switch-case` flow controllers, handles edge-case transaction guards, and utilizes pure Java testing harnesses.

---

## ⚙️ Functional Requirements & Business Rules

### 1. Account State Initialization
* The terminal tracks a single account's financial state using a mutable `double` field representing the account balance.
* The balance must initialize with a default opening value (e.g., **$1000.00**).

### 2. The Interaction State Machine (`switch-case`)
The terminal presents an infinite command loop displaying a cleanly numbered terminal selection dashboard:
* **`Option 1: Check Balance`**: Output the exact current real-time state of the account balance.
* **`Option 2: Deposit Funds`**: Request an input number from the keyboard and apply a positive mutation to the account balance state.
* **`Option 3: Withdraw Funds`**: Request an input number from the keyboard and apply a negative mutation to the account balance state.
* **`Option 4: Exit`**: Gracefully close open terminal input streams, break the execution state loop, and output a friendly session termination message.

### 3. Transaction Validation Guards (Defensive Programming)
To mirror real banking systems, the core calculations must be wrapped in defensive guard clauses:
* **The Negative Value Guard**: For both deposits and withdrawals, if an operator inputs a value less than or equal to zero (e.g., `-$50.00` or `$0.00`), the transaction must be explicitly **denied** with an error message, preserving the account's state from corruption.
* **The Overdraft Limit Guard**: During a withdrawal attempt, the system must compute a safety evaluation. If the requested amount is strictly greater than the current balance, the transaction must be **blocked** and print: `"Transaction Denied: Insufficient Funds"`.
* **The Invalid Input Catch-All**: If the user inputs a character or menu integer outside the `1–4` threshold, a fallback choice must catch the input gracefully, logging an invalid action statement without crashing out of the application lifecycle.

---

## 📁 Class Architecture & Separation of Concerns

To prepare your system structure for a premium portfolio grade, the engine code is distributed into three isolated classes:

* **`Main.java`**: The lightweight application bootstrapper. Its unique responsibility is creating the interaction manager object instance and calling its public boot button.
* **`ATMConsoleUI.java`**: The user interface manager. It owns the terminal `Scanner` pipeline, runs the infinite menu loop, displays the text options pane, handles user inputs, and passes clean primitive parameters down into the core banking engine.
* **`ATMTerminal.java`**: The core banking calculation processor. It contains the account balance state array and public conditional rule evaluations (`deposit()`, `withdraw()`). **Crucial architecture rule: No Scanner or console input handling code may exist inside this file.**
* **`ATMTerminalTest.java`**: The dedicated test script harness using plain automated assertions to execute headless scenario mutations (e.g., confirming that an overdraft attempt correctly returns a denial token).