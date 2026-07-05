import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        //take input
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Length number");
        int num1=sc.nextInt();

        System.out.println("Enter Breadth number");
        int num2=sc.nextInt();

        //operations
        int sum=num1+num2;
        int  difference=num1-num2;
        int product=num1*num2;
        int  average=(num1+num2)/2;

        System.out.println("The sum of "+num1+" and "+num2+" is "+sum);
        System.out.println("The difference of "+num1+" and "+num2+" is "+difference);
        System.out.println("The product of "+num1+" and "+num2+" is "+product);
        System.out.println("The average of "+num1+" and "+num2+" is "+average);

        sc.close();
    }
}