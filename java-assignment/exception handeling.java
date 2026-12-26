import java.util.InputMissMatch
import java.util.Scanner
public class example1{

    public static void main(String[] args) {
        Thread.currentThread.sleep(1000)
        try{
        Scanner scan = new Scanner(System.in);
        System.out.print("please enter an integer : ");
        int num = scan.nextInt();
        System.out.println("calculating the square...");
        int square = num*num;
        System.out.println(square);
        scan.close();
    }
    catch(InputMismatchException e) {
        System.out.println("Invalid input. Please enter a valid integer.");
    }
}