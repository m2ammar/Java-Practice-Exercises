import java.util.Scanner;

public class Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //taking input by print sout once and writing sc to read input five times
        System.out.println("Enter 5 Numbers");
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int num3= sc.nextInt();
        int num4= sc.nextInt();
        int num5= sc.nextInt();

        //using array
        int[] numbers={num1,num2,num3,num4,num5};

        System.out.println("You entered "+numbers[0]);
        System.out.println("You entered "+numbers[1]);
        System.out.println("You entered "+numbers[2]);
        System.out.println("You entered "+numbers[3]);
        System.out.println("You entered "+numbers[4]);
    }
}
