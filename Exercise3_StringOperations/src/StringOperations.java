import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = "";
        boolean running = true;

        while (running) {
            System.out.println("--------------------");
            System.out.println("1. Enter a string");
            System.out.println("2. Display the string");
            System.out.println("3. Reverse the string");
            System.out.println("4. Count number of words");
            System.out.println("0.  Exit");
            System.out.println("--------------------");

            System.out.print("Menu - Enter The Number Of Opertion You Want: ");
            int presedKey = scanner.nextInt();
            scanner.nextLine();

            switch (presedKey) {
                case 1:
                    System.out.print("Enter A Word Or Sentence: ");
                    text = scanner.nextLine();
                    break;
                case 2:
                    System.out.println(text);
                    break;
                case 3:
                    String reversedText = "";
                    for (int i = 0; i < text.length(); i++) {
                        reversedText = text.charAt(i) + reversedText;
                    }
                    System.out.println(reversedText);
                    break;
                case 4:
                    String[] wordList= text.trim().split(" ");
                    System.out.println(wordList.length);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }

            if (running) {
                System.out.println("\nPress any key to return to the menu...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
