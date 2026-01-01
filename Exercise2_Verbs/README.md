## Exercise 2 – Verb Conjugator

### Description

This Java program reads a **first group French verb** (ending in `-er`) and displays its conjugation in the **present tense**. The program assumes the verb is a **regular first-group verb** and performs a simple check to ensure it ends with `er`.

The conjugation follows the standard French endings for the present tense:

- je …e
- tu …es
- il/elle …e
- nous …ons
- vous …ez
- ils/elles …ent

---

### How it Works

1. The program prompts the user to enter a verb.
2. It checks whether the verb ends with `"er"`. If it does not, the program does nothing.
3. If valid:
    - The last two characters `"er"` are removed to find the **stem**.
    - The stem is combined with the standard endings to form each conjugated form.
4. Each form is printed to the console.