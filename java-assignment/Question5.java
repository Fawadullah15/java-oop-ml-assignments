import java.util.Scanner;

public class Question_5_______MarksAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;

        for (int subject = 1; subject <= 5; subject++) {
            System.out.print("Enter marks for subject " + subject + ": ");
            double marks = input.nextDouble();
            total = total + marks;
        }

        double average = total / 5.0;

        System.out.println("Total marks = " + total);
        System.out.println("Average marks = " + average);

        input.close();
    }
}
