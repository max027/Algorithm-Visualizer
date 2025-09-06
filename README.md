# 🔄 Sorting Algorithm Visualizer

A simple interactive console application that visualizes sorting algorithms step-by-step.

## ✨ Features

- **Interactive Step-by-Step Execution** - Press Enter to proceed through each step
- **Two Sorting Algorithms**:
    - 🔄 Bubble Sort
    - 🎯 Selection Sort
    - 🔀 Merge Sort
- **Pretty Console Output** with emojis and borders
- **Real-time Array Visualization** showing comparisons and swaps

## 🚀 How to Run

1. **Compile the Java file:**
   ```bash
   mvn clean compile
   ```

2. **Run the program:**
   ```bash
   mvn exec:java
   ```

## 📋 Usage

1. **Enter an array** - Input numbers separated by spaces (e.g., `5 2 8 1 9`)
2. **Choose sorting algorithm** - Select Bubble Sort or Selection Sort
3. **Follow along interactively** - Press Enter to see each step
4. **Watch the visualization** - See comparisons, swaps, and final result

## 📸 Sample Output

```
╔═══════════════════════════════════╗
║   SORTING ALGORITHM VISUALIZER   ║
╚═══════════════════════════════════╝

┌─────────────────────┐
│    BUBBLE SORT      │
└─────────────────────┘
Starting array:
  [5, 2, 8, 1]

📋 Pass 1:
  🔍 Comparing 5 and 2
  🔄 Swapped!
  Array now:
    [2, 5, 8, 1]
```

## 🎯 What You'll Learn

- How **Bubble Sort** compares adjacent elements and bubbles larger values to the end
- How **Selection Sort** finds the minimum element and places it in the correct position
- Step-by-step algorithm execution with real-time feedback


## 🔧 Requirements

- Java 8 or higher
- Maven 3.6 or higher
- Console/Terminal that supports Unicode characters for best visual experience


**Made with ❤️ for learning sorting algorithms**