import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        System.out.println("Enter a number");

        try {
            a = sc.nextInt();
            System.out.printf("\nYou entered %d", a);

        }
        catch (InputMismatchException e){
            System.out.println("Only Integers are allowed");
        }//finally that is executed in both cases (try & catch)
//        finally{
//            System.out.println("\nThis will always execute");
//        }
        System.out.println("\nThis will always execute");

    }
}