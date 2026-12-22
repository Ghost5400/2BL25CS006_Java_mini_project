# Array Statistics & Search

**OOP with Java (1BCS302) micro-project, Problem No. 8**

Aditya Gothe (USN 2BL25CS006), 3rd Semester CSE, BLDEA's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur.

- **Project page:** https://ghost5400.github.io/2BL25CS006_Java_mini_project/
- **Report (PDF):** [docs/report.pdf](docs/report.pdf)
- **Source code:** [src/ArrayStatistics.java](src/ArrayStatistics.java)

## What it does
Reads an integer array and reports its minimum, maximum, mean, median and mode. Then it searches for values with both linear search (original array) and binary search (sorted copy), showing the position found and the number of comparisons each search made.

## How to run
```
cd src
javac ArrayStatistics.java
java ArrayStatistics
```

## Sample run
```
Enter number of elements: 8
Enter 8 integers:
45 12 78 34 12 89 56 23
Minimum : 12
Maximum : 89
Mean    : 43.63
Median  : 39.50
Mode    : 12 (occurs 2 times)
Enter value to search: 56
Linear Search : found at position 7 of original array, comparisons = 7
Binary Search : found at position 6 of sorted array, comparisons = 2
```

## Concepts used
Arrays, loops, bubble sort, linear and binary search, classes and objects, encapsulation, constructors, switch-based menu.

## Project structure
```
src/ArrayStatistics.java   Java program
docs/report.pdf            Micro-project report
docs/index.html            Project web page (GitHub Pages)
```
