import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your total marks");
        int marks = sc.nextInt();

        if (marks >= 90) {
            System.out.println("Pass. You have achieved A grade");
        } else if (marks >= 80 && marks <= 89) {
            System.out.println("Pass. You have achieved B grade");
        } else if (marks >= 70 && marks <= 79) {
            System.out.println("Pass. You have achieved C grade");
        }else if (marks>=60 && marks<=69) {
            System.out.println("Pass. You have achieved D grade");
        } else{
            System.out.println("Fail");
        }
    }
}
