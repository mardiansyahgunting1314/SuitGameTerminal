# Suit Game Terminal

A rock-paper-scissors game (*suit*: gunting, batu, kertas) for the command line, written in Kotlin. You play one round against the computer. Prompts are in Indonesian.

## Task

This project was a course task (Chapter 3).

![image](https://user-images.githubusercontent.com/74137303/210126167-52d761b5-2e2f-4be5-b0ec-62a4135d697b.png)

## Result

![image](https://user-images.githubusercontent.com/74137303/214003298-bd6601dc-c3fc-4128-8454-b7ea8f40be5c.png)

## Features

- The computer picks `gunting` (scissors), `batu` (rock) or `kertas` (paper) at random
- Input is not case-sensitive
- Prints the winner and the winning move, or `Draw`
- Prints a message when the input is not one of the three choices

## Requirements

- JDK
- IntelliJ IDEA with Kotlin support (the repository is an IntelliJ project)

## Installation

```bash
git clone https://github.com/mardiansyahgunting1314/SuitGameTerminal.git
```

Open the folder in IntelliJ IDEA.

## Usage

Run `main` in `src/main/kotlin/Main.kt`, then type `gunting`, `batu` or `kertas` at the `Input :` prompt.

In the output, `Pemain 2` is you and `Pemain 1` is the computer.

## Project structure

```text
src/main/kotlin/
  Main.kt         # entry point
  ConsoleUi.kt    # input and output
  SuitGame.kt     # game logic
  Choice.kt       # gunting, batu, kertas and which beats which
  GameResult.kt   # result of a round
TugasChapter3.iml # IntelliJ module file
```

## Limitations

- One round per run, with no score keeping.
