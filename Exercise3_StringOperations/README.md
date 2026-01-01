## Exercise 3 – String Operations Menu

### Description

This Java program allows performing **multiple operations** on a string entered by the user. It provides a **menu-driven interface** where the user can choose an operation and the program returns to the menu after completing each operation.

The available operations are:

1. **Enter:** Read a string from the keyboard and store it in a variable.
2. **Display:** Display the stored string.
3. **Reverse:** Reverse the string and display it.
4. **Number of words:** Count the number of words in the string. Words are separated by spaces, and multiple consecutive spaces are handled correctly.

The program continues to display the menu until the user chooses to exit.

---

### How it Works

1. The program displays a menu with numbered options.
2. The user selects an option by entering a number.
3. Depending on the selection:
    - **1:** The program prompts for a string and stores it in the variable `text`.
    - **2:** The program prints the current value of `text`.
    - **3:** The program reverses the string using a loop and displays the reversed text.
    - **4:** The program counts words by splitting the string at spaces and prints the total number of words.
4. After completing the operation, the program prompts:  
   `"Press any key to return to the menu..."`  
   and waits for the user to continue.
5. **0** exits the program.