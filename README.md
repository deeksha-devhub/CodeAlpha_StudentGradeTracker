# Student Grade Tracker

A console-based Java application for managing student grades. It records each student's marks, calculates totals, averages and grades, and generates a class summary.

Developed as part of the **CodeAlpha Java Programming Internship**.

## Features

- Add students with contact details and marks in three subjects
- View all students with total, average and grade
- Class summary with class average, highest and lowest performer
- Search for a student by roll number
- Delete a student by roll number
- Input validation for marks (0–100) and unique roll numbers

## Grading Scale

| Average       | Grade |
|---------------|-------|
| 90 and above  | A     |
| 70 to below 90 | B    |
| 40 to below 70 | C    |
| Below 40      | F     |

## Technologies Used

- Java 25
- Object-Oriented Programming
- Java Collections (`ArrayList`)

## Project Structure

```
CodeAlpha_StudentGradeTracker/
├── src/
│   ├── Main.java           # Menu and user input
│   ├── GradeManager.java   # Student operations and reports
│   └── Student.java        # Student data and calculations
├── .gitignore
└── README.md
```

## How to Run

**Using IntelliJ IDEA**

1. Clone or download this repository.
2. Open the project folder in IntelliJ IDEA.
3. Select JDK 25.
4. Run `Main.java`.

**Using the terminal**

```
javac -d out src/*.java
java -cp out Main
```

## Sample Output

```
===== Student Grade Tracker =====
1. Add student
2. View all students
3. Summary report
4. Search student
5. Delete student
6. Exit
Enter your choice: 2
Roll Number: CSE101
Name: Test Student
Total marks: 269
Average marks: 89.67
Grade: Grade B
=============================
```

## Future Enhancements

- Save and load student data using files
- Update existing student records
- Email and phone number validation
- Sort students by name or average

## Author

**Deeksha M M**
Computer Science and Engineering
VSB College of Engineering Technical Campus