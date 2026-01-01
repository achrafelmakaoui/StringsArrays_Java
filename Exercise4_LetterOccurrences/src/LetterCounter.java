import java.util.Scanner;
import java.util.Arrays;

public class LetterCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a line of text (max. 100 characters): ");
        String text = scanner.nextLine().toUpperCase();

        int[] nb_occurrences = new int[26];

        System.out.println("The string " + text + " contains:");

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            nb_occurrences[ch - 'A']++;
        }
        for (int i = 0; i < nb_occurrences.length; i++) {
            if (nb_occurrences[i] > 0) {
                char letter = (char) (i + 65);
                System.out.println("---> "+ nb_occurrences[i] + " occurrence of the letter " + letter);
            }
        }
    }
}
