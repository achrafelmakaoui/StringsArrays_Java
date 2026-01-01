import java.util.Scanner;
import java.util.Arrays;

public class GradesManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfStudents = 10;
        double[] grades = new double[numberOfStudents];

        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = scanner.nextDouble();
        }

        sortAndDisplay(grades);

        double average = calculateAverage(grades);
        System.out.println("Average grade: " + average);

        displayMinMax(grades);

        System.out.print("Enter a grade to count: ");
        double value = scanner.nextDouble();
        int occurrences = countOccurrences(grades, value);
        System.out.println("Number of students with this grade: " + occurrences);

        scanner.close();
    }

    public static void sortAndDisplay(double[] grades) {
        Arrays.sort(grades);
        System.out.println("Sorted grades: " + Arrays.toString(grades));
    }

    public static double calculateAverage(double[] grades) {
        double sum = 0;

        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        return sum / grades.length;
    }

    public static void displayMinMax(double[] grades) {
        double min = grades[0];
        double max = grades[0];

        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < min) {
                min = grades[i];
            }
            if (grades[i] > max) {
                max = grades[i];
            }
        }

        System.out.println("Lowest grade: " + min);
        System.out.println("Highest grade: " + max);
    }

    public static int countOccurrences(double[] grades, double value) {
        int count = 0;

        for (int i = 0; i < grades.length; i++) {
            if (grades[i] == value) {
                count++;
            }
        }

        return count;
    }
}
