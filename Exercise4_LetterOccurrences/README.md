## Exercise 4 – Letter Occurrence Counter

### Description

This Java program reads a string from the user and counts the **occurrences of each letter** in the alphabet, **ignoring case**. Only letters that appear at least once are displayed.

The program uses a **26-element array** to store counts for each letter:

- Index 0 → `'A'`
- Index 1 → `'B'`
- …
- Index 25 → `'Z'`

---

### How it Works

1. The user is prompted to enter a string (up to 100 characters).
2. The program converts the string to **uppercase** to treat lowercase and uppercase letters the same.
3. For each character in the string:
    - It calculates the array index using:
      ```java
      index = ch - 'A'
      ```
    - This maps `'A'` → 0, `'B'` → 1, … `'Z'` → 25.
    - It increments the corresponding counter in the array.
4. After processing all characters, the program iterates through the array and prints **only letters that appear at least once**, showing the number of occurrences.
