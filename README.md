# Java – Chaînes de caractères et Tableaux

Ce dépôt contient une série d’exercices en Java portant sur la manipulation des tableaux, des chaînes de caractères et des structures de contrôle.

Chaque exercice comprend :
- une **description du problème**,
- une **description de la solution proposée**,
- une **illustration de l’exécution du programme** à l’aide de captures d’écran.

---

## Table des matières

1. [Exercice 1 – Gestion des notes des étudiants](#exercice-1--gestion-des-notes-des-étudiants)
2. [Exercice 2 – Conjugaison d’un verbe du premier groupe](#exercice-2--conjugaison-dun-verbe-du-premier-groupe)
3. [Exercice 3 – Opérations sur une chaîne de caractères](#exercice-3--opérations-sur-une-chaîne-de-caractères)
4. [Exercice 4 – Comptage des occurrences des lettres](#exercice-4--comptage-des-occurrences-des-lettres)

---

## Exercice 1 – Gestion des notes des étudiants

### Problème

L’objectif de cet exercice est de développer un programme Java permettant de gérer les notes d’un groupe d’étudiants.  
Les notes sont saisies au clavier et stockées dans un tableau.

Le programme doit permettre :
- le tri et l’affichage des notes,
- le calcul de la moyenne,
- l’affichage de la note minimale et de la note maximale,
- le comptage du nombre d’étudiants ayant une note donnée.

### Solution

La solution proposée utilise :
- un tableau de type `double` pour stocker les notes,
- la méthode `Arrays.sort()` pour trier le tableau,
- des boucles pour parcourir les données,
- des méthodes distinctes pour chaque fonctionnalité (moyenne, minimum, maximum, occurrences).

### Exécution du programme

📸 *Capture d’écran de l’exécution du programme :*

![Exercice 1 – Exécution](Images/ex1-run.png)

---

## Exercice 2 – Conjugaison d’un verbe du premier groupe

### Problème

Cet exercice consiste à écrire un programme Java qui lit un verbe français du premier groupe (terminant par **-er**) et affiche sa conjugaison au présent de l’indicatif.  
Le programme doit vérifier que le verbe se termine bien par **« er »** et supposer qu’il est régulier.

### Solution

La solution repose sur :
- la lecture du verbe à l’aide de la classe `Scanner`,
- la vérification de la terminaison avec la méthode `endsWith("er")`,
- l’extraction du radical à l’aide de `substring`,
- l’ajout des terminaisons du présent pour chaque pronom personnel.

### Exécution du programme

📸 *Capture d’écran de l’exécution du programme :*

![Exercice 2 – Exécution](Images/ex2-run.png)

---

## Exercice 3 – Opérations sur une chaîne de caractères

### Problème

Le but de cet exercice est de créer un programme Java proposant un menu permettant d’effectuer différentes opérations sur une chaîne de caractères :

1. Saisir une chaîne de caractères,
2. Afficher la chaîne,
3. Inverser la chaîne,
4. Compter le nombre de mots.

Après chaque opération, le programme doit revenir au menu après l’affichage du message demandant à l’utilisateur d’appuyer sur une touche.

### Solution

La solution met en œuvre :
- une boucle `while` pour afficher le menu en continu,
- une structure `switch` pour gérer les choix de l’utilisateur,
- des méthodes de manipulation des chaînes (`charAt`, `split`, `trim`),
- un booléen pour contrôler l’exécution du programme.

### Exécution du programme

📸 *Capture d’écran de l’exécution du programme :*

![Exercice 3 – Exécution](Images/ex3-run1.png)

![Exercice 3 – Exécution](Images/ex3-run2.png)

![Exercice 3 – Exécution](Images/ex3-run3.png)

---

## Exercice 4 – Comptage des occurrences des lettres

### Problème

Cet exercice vise à écrire un programme Java qui compte le nombre d’occurrences de chaque lettre de l’alphabet dans une chaîne saisie par l’utilisateur, sans distinguer les majuscules des minuscules.  
Seules les lettres apparaissant au moins une fois doivent être affichées.

### Solution

La solution utilise :
- un tableau de taille 26 pour représenter les lettres de **A à Z**,
- la conversion du texte en majuscules afin d’ignorer la casse,
- l’arithmétique des caractères (`ch - 'A'`) pour associer chaque lettre à un index du tableau,
- un parcours du tableau pour afficher uniquement les lettres présentes.

### Exécution du programme

📸 *Capture d’écran de l’exécution du programme :*

![Exercice 4 – Exécution](Images/ex4-run.png)

---

## Remarque

Ces exercices permettent de consolider les notions fondamentales de Java, notamment :
- la manipulation des tableaux,
- le traitement des chaînes de caractères,
- l’utilisation des boucles et des structures conditionnelles,
- la lecture des données saisies au clavier.
