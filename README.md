# Boo — virtual pet (Java)

![tests](https://github.com/andreabanuelos/virtual-pet/actions/workflows/tests.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![JUnit](https://img.shields.io/badge/tests-JUnit%204-25A162)

A Tamagotchi-style console game where you look after **Boo**, a virtual pet.
Boo has four needs — food, sleep, happiness and health — that drop as real time
passes. Feed it, play with it, put it to bed and give it medicine to keep it alive,
earn coins and XP, level up and unlock new food and games in the shop.

Team project for the object-oriented programming course at **UPV/EHU**
(Computer Engineering, 1st year, 2025/26). The game and the code are in Basque.

<p align="center"><img src="docs/demo.png" alt="Boo running in the terminal" width="520"></p>

## Features

- **Four status bars** (0–100) that lose points every 10 minutes of play.
  The clock stops while the game is closed, so Boo is "frozen" until you come back.
- **Food system** with five food types, each with its own effect on health and
  happiness (fast food is fun but unhealthy, fruit is the opposite…).
- **Games**: playing the same game twice in a row only gives half the happiness.
- **Levels and coins**: playing gives coins, every action gives XP, and each
  level (up to 4) unlocks new items in the shop.
- **Fridge, medicine box and shop** to store, use and buy items.
- **Save / load**: the game is saved to `partida.txt` when you exit and loaded on start.
- **Game over** when Boo's health reaches 0 (the save file is deleted).
- **Input validation**: wrong or out-of-range input never crashes the game.

## Design highlights

| Concept | Where |
| --- | --- |
| Singleton pattern | `Boo`, `Hozkailua`, `Denda`, `JolasenKutxa`, `BotikaKutxa`, `Teklatua` |
| Abstract class + polymorphism | `Janaria` → `FrutaEtaBarazkia`, `JanariAzkarra`, `Edaria`, `Gozokia`, `HaragiaEtaArraina` |
| Composition / delegation | `Boo` delegates each need to `Elikadura`, `Loa`, `Alaitasuna`, `Osasuna` |
| File I/O + exceptions | `JokoNagusia` (save/load, `IOException`), `Teklatua` (`NumberFormatException`) |
| Unit tests | `test/` — JUnit 4, normal and edge cases |

### Class diagram

![Class diagram](docs/class-diagram.png)

The full sequence diagram is in [`docs/sequence-diagram.jpg`](docs/sequence-diagram.jpg).

## Getting started

Requirements: a JDK (17 or newer) and `make`.

```bash
git clone https://github.com/andreabanuelos/virtual-pet.git
cd virtual-pet
make run      # compile and play
make test     # run the JUnit tests (downloads JUnit into lib/ the first time)
make clean    # remove build files
```

Without `make`:

```bash
javac -encoding UTF-8 -d build/classes src/packProiektua/*.java
java -cp build/classes packProiektua.JokoNagusia
```

## Project structure

```
virtual-pet/
├── src/packProiektua/      # game source code
├── test/packProiektua/     # JUnit tests
├── docs/                   # class & sequence diagrams, screenshot
├── .github/workflows/      # runs the tests on every push
└── Makefile
```

## Basque glossary

| Basque | English | | Basque | English |
| --- | --- | --- | --- | --- |
| Elikadura | Nutrition | | Hozkailua | Fridge |
| Loa | Sleep | | Denda | Shop |
| Alaitasuna | Happiness | | Jolasa | Game |
| Osasuna | Health | | Botika | Medicine |
| Janaria | Food | | Txanponak | Coins |
| Maila | Level | | Teklatua | Keyboard |

## Team

Ainara, Alaia, Andrea Bañuelos, Nagore and Nahia.

## Changes after the course

The code is the version we submitted, with a few fixes made afterwards:

- Source files converted to UTF-8 so they compile on Linux/macOS (one file was saved as Windows-1252).
- Level-up logic fixed: it was duplicated and had no maximum level.
- The game now ends when Boo's health reaches 0, as described in our report.
- The "sleep" option now uses the existing `loaKudeatu()` method (as in the sequence diagram).
- The original JUnit tests were not kept, so the test suite was rewritten, together with a `Makefile` and a GitHub Actions workflow.
