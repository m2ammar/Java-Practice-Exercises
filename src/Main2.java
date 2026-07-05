import java.util.Scanner;

public class Main2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 no.");
        int a = sc.nextInt();

        System.out.println("Enter another no.");
        int b =sc.nextInt();

        System.out.println("Enter  another no.");
        int c =sc.nextInt();

        System.out.println("Enter another  no.");
        int d =sc.nextInt();

        System.out.println("lastly ");
        int e =sc.nextInt();

        int[] no ={a, b,c,d,e};

        double aver= (a+b+c+d+e)/5;
        System.out.println("The average is: "+aver);


    }
}
