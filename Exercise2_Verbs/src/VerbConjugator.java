import java.util.Scanner;

public class VerbConjugator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un verbe du premier groupe :");
        String verb = scanner.nextLine();

        if (verb.endsWith("er")) {
            String value = verb.substring(0, verb.length() - 2);

            System.out.println("Verb " + verb + " Conjugation In The Present:");
            System.out.println("-->  Je " + value + "e");
            System.out.println("-->  Tu " + value + "es");
            System.out.println("-->  Il / Elle " + value + "e");
            System.out.println("-->  Nous " + value + "ons");
            System.out.println("-->  Vous " + value + "ez");
            System.out.println("-->  Ils / Elles " + value + "ent");

        }

        scanner.close();
    }
}
