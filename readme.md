# Text Editor – Undo & Redo Demo

A lightweight Java-based text editor engine with **Undo/Redo** functionality.  
It demonstrates clean separation of editor actions using **enum-driven OOP design**.

---

## Features

- `type(char)` and `type(String)` – append text
- `delete()` and `delete(int n)` – remove characters
- `undo()` – revert last action
- `redo()` – re-apply reverted action
- `export()` – get current content safely

---

## Technologies

- Java 21
- Maven
- Lombok (for boilerplate reduction)
- SLF4J + Logback (for logging)
