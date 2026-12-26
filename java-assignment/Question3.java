import java.util.Scanner;

public class Question_3_____TemperatureConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // The exercise sheet shows 32.4, so that value is used here.
        double fahrenheit = (9.0 / 5.0) * celsius + 32.4;

        System.out.println("Temperature in Fahrenheit = " + fahrenheit);

        input.close();
    }
}
