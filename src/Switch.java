import java.util.Scanner;

public class Switch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        /*
        System.out.println("Enter your Grade");
        char grade=sc.next().charAt(0);
        switch (grade){
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Very Good");
                break;
            case 'C':
                System.out.println("Good effort");
                break;
            case 'D':
                System.out.println("Need Improvement");
                break;
            case 'F':
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid Grade");



        }*/
        System.out.println("Enter a word");
        String word=sc.next();

        char a=word.charAt(0);
        char b=word.charAt(1);
        System.out.println(a);
        System.out.println(b);

    }
}
