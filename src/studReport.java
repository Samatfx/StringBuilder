import java.util.Scanner;

public class studReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String[] names = new String[3];
        int[] grades = new int[3];
        int[] ages = new int[3];
        int sum = 0;
        double average = 0;

        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter your name: ");
            names[i] = sc.nextLine();

            System.out.println("Enter your age: ");
            ages[i] = sc.nextInt();
            do {
                System.out.println("Enter your grade: ");
                grades[i] = sc.nextInt();

                if (grades[i] < 0 || grades[i] > 100) {
                    System.out.println("Error!");
                }
            } while (grades[i] < 0 || grades[i] > 100);
            sum += grades[i];
            sc.nextLine();
        }

        average = (double) sum / grades.length;
        sb.append("===== STUDENT REPORT ======\n");
        for (int i = 0; i < names.length; i++) {
            sb.append(i + 1).append(". ");
            sb.append(names[i]);
            sb.append(" | Age: ").append(ages[i]);
            sb.append(" | Grade: ").append(grades[i]);
            sb.append("\n");
        }
        sb.append("\nAverage grade: ");
        sb.append(String.format("%.2f", average));

        String report = sb.toString();
        System.out.println(report);
    }
}