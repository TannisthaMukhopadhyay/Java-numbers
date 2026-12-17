# Number & Logic Craft in Java

A collection of Java programs exploring array ordering, digit frequency sorting, base conversion, and calendar date logic—written as part of my first-year engineering journey where structured syntax meets patient problem-solving.

## Overview

Working through rule-based problems—such as alternating array rearrangement, digit ordering, number-system conversion, and day-of-year date calculations—helps build clean control flow, input validation, and awareness of edge cases. Each program in this repository focuses on straightforward, readable logic.

## Programs Included

| Program | What It Does | Key Concepts |
| :--- | :--- | :--- |
| `GreatLessRearrangement.java` | Takes `N` (`3`–`9`) positive integers and rearranges them into an alternating greater/lesser wave pattern | Input validation loops, arrays, conditional swapping (`>` / `<`) |
| `DigitFrequencySort.java` | Counts digit occurrences (`0–9`) of a positive integer and prints its descending and ascending rearrangements | Frequency arrays, digit extraction, leading-zero handling |
| `DecimalToBinary.java` | Converts decimal numbers into binary representation | Base-2 arithmetic, loops/arrays/strings, boundary values (`0`) |
| `DateCalculator.java` | Converts a day-of-year number (`1–366`) and year into a date and calculates the date `N` (`1–100`) days later | Leap-year rule (`4`, `100`, `400`), day-to-month subtraction, bounds checking |

## Getting Started

### Prerequisites
- Java Development Kit (JDK) installed (`javac` and `java` available in your environment)

### Compile and Run
```bash
javac FileName.java
java FileName
