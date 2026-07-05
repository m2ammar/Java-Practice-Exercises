import java.util.Scanner;

public class Exception4 {
    public static void main(String[] args) {
        int age;
        Scanner scanner= new Scanner(System.in);
        System.out.print("Age:");
        age = scanner.nextInt();
        if(age<18)
            throw new IllegalArgumentException("Under age");
        else
            System.out.println("Welcome");
    }
}