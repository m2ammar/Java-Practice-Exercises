import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age = 0;

        System.out.println("Enter your age");

        try {
            age = sc.nextInt();

            if(age < 18){
                throw new IllegalArgumentException("Under age");
            } else {
                System.out.println("Welcome");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input: Please enter a number only");
        }
    }
}
