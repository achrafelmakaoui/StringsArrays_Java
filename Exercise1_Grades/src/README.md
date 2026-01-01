## Exercise 1 – Grades Manager

### Description

This Java program allows managing a set of student grades entered via the keyboard. The program performs several operations on the grades array:

1. Sorts and displays the list of grades.
2. Calculates and displays the average grade.
3. Displays the highest and lowest grades.
4. Counts the number of students with a specific grade entered by the user.

The program uses `Arrays.sort()` to sort the array efficiently and provides clear output for each operation.

---

### How it Works

1. The program initializes an array to store grades for 10 students.
2. It prompts the user to enter each student’s grade.
3. After all grades are entered:
    - The grades are sorted and displayed.
    - The average of all grades is calculated and displayed.
    - The minimum and maximum grades are displayed.
    - The user can input a specific grade to count how many students received that grade.
4. The program uses methods to separate functionality:
    - `sortAndDisplay()` – sorts and prints grades.
    - `calculateAverage()` – computes the average.
    - `displayMinMax()` – finds and prints the lowest and highest grades.
    - `countOccurrences()` – counts how many students have a specific grade.