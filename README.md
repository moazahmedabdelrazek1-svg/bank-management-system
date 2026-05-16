# 🏦 Bank Management System

A fully functional desktop banking application built with Java and JavaFX, featuring a clean graphical user interface and core banking operations.

## 📌 About

This project simulates a real-world bank management system with a graphical user interface. Users can create accounts and perform standard banking operations through an intuitive desktop app. The system is built using **Object-Oriented Programming** principles to model real-world banking entities cleanly and maintainably.

## 🎯 Features

- ✅ Create and manage bank accounts
- ✅ Deposit funds
- ✅ Withdraw funds (with balance validation)
- ✅ Transfer funds between accounts
- ✅ Check account balance
- ✅ Clean and intuitive JavaFX GUI

## 🛠️ Built With

- **Java** — Core language
- **JavaFX** — GUI framework for the desktop interface
- **OOP Principles** — Encapsulation, Inheritance, Abstraction

## 🖥️ Screenshots

> *(Add screenshots of your app here after uploading)*

## 🚀 How to Run

**Requirements:** Java 11+ and JavaFX SDK installed

```bash
# Clone the repository
git clone https://github.com/moaz-ahmed/bank-management-system.git

# Navigate to the project directory
cd bank-management-system

# Compile and run (with JavaFX)
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml Main.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml Main
```

> Or open the project in **IntelliJ IDEA** and run `Main.java` directly.

## 🏗️ Project Structure

```
bank-management-system/
│
├── Main.java              # Entry point
├── Account.java           # Account model (OOP base class)
├── SavingsAccount.java    # Savings account (extends Account)
├── BankController.java    # JavaFX controller
└── bank.fxml              # JavaFX UI layout
```

## 📚 What I Learned

- Building complete desktop GUI applications with JavaFX
- Applying OOP design: encapsulation, inheritance, and abstraction
- Separating business logic from UI (MVC pattern)
- Handling user input validation and edge cases

---

> **Course:** Object-Oriented Programming — Alexandria University
