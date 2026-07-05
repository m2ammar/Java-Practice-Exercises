import java.util.Scanner;

public class IfElserev {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*
        System.out.println("Enter temperature");
        int tempt =sc.nextInt();

        if( tempt <=9){
            System.out.println("It's Freezing!");
        }else if(tempt >=10 && tempt<=25){
            System.out.println("It's cool.");
        }else if(tempt >25){
            System.out.println("It's Hot!");
        }*/

        /*
        System.out.println("Enter you age");

        int age = sc.nextInt();

        if (age <= 12){
            System.out.println("You are a child");
        }else if(age >12 && age<=19){
            System.out.println("You are a teenager ");
        }else if(age >=20){
            System.out.println("You are an adult");
        }*/

        System.out.println("Enter your age");
        int age = sc.nextInt();

        System.out.println("Enter your marks");
        double marks =sc.nextDouble();

        if(age <18) {
            if (marks < 50) {
                System.out.println("Too young and failed");
            } else if (marks >= 50) {
                System.out.println("Too young and  passed");
            }
        }
            if(age >=18){
                if(marks <50){
                    System.out.println("Adult but Failed");
                }else if(marks>=50){
                    System.out.println("Adult and passed");
                }
            }

    }
}
