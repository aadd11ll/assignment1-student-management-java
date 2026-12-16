# Student Management System

## Overview

This Java program keeps basic student information and groups students in a course. It demonstrates classes, constructors, private fields, getters and setters, arrays of objects, loops, conditions, and simple calculations. `Main` creates five students, updates their GPAs and credits, and prints individual and course results.

## Classes

### Student

`Student` stores a name, ID, major, GPA, and earned credits. The constructor receives the first three values and starts GPA and credits at zero. Getters read fields; setters and `updateGPA` check values before changing them. `addCredits` increases the credit total, `isHonors` checks whether GPA is at least 3.5, and `toString` formats a student record.

### Course

`Course` stores its name, instructor, and an array of `Student` references. This is a composition relationship in this program: a course groups the student objects used for its calculations. `addStudent` places a student at a valid free index. `courseAverageGPA` averages occupied positions only, and `highestCreditStudent` finds the student with the most credits. An empty course returns 0.0 for its average and `null` for its highest-credit student.

### Main

`Main` builds the five student objects and a course. Its three static methods find the highest GPA student, count honors students, and add up credits. Empty positions in an array are skipped. The GPA and credit figures in the example are sample data.

## Compile and run

Use Java 8 or later. From the project root:

```sh
cd src
javac *.java
java Main
```

The compiled `.class` files are ignored by Git.

## Results

| Result | Value |
| --- | --- |
| Course average GPA | 3.50 |
| Highest-credit student | Mazhitov Aslan, 49 credits |
| Highest GPA student | Temirsaid Bekhan, 3.95 |
| Honors students | 3 |
| Total credits | 203 |

### Program output

![Program output](docs/screenshots/program-output.png)

## Reflection

The exercise helped me connect the idea of an object with a real record: each `Student` keeps its own values, while `Course` works with an array of those objects. I also used loops to compute results without writing separate calculations for every student.

One detail that needed care was handling unused positions in the course array. Skipping `null` entries keeps the average and maximum-credit calculation correct even when the course has fewer students than its capacity. Private fields and validation methods make it easier to prevent invalid GPA or credit values and keep the rest of the program from changing them directly.

## Project structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── program-output.png
├── README.md
└── .gitignore
```
