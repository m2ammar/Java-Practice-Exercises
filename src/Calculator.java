import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);


        while(true){
        System.out.println("Enter a number");
        double num1=sc.nextDouble();

        System.out.println("Enter another number");
        double num2=sc.nextDouble();
        sc.nextLine();

        System.out.println("What operations you wanna perform");
        char operation=sc.next().charAt(0);
        switch(operation) {
            case '+':
                System.out.println("Addition " + (num1 + num2));
                break;
            case '-':
                System.out.println("Subtraction " + (num1 - num2));
                break;
            case '*':
                System.out.println("Multiplication " + (num1 * num2));
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Can not divide by zero");
                } else {
                    System.out.println("Division " + (num1 / num2));
                }
                break;
            default:
                System.out.println("Invalid operation");
            }

            System.out.println("You want  to continue?? (y/n)");
        char choice= sc.next().charAt(0);

        if(choice == 'n' || choice =='N'){
            System.out.println("Exiting.... Goodbye!");
            break;

            }
        }
    }
}
