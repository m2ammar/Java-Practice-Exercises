import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*
        int[] numbers = new int[5];

        for(int i=0; i<5; i++){
            System.out.println("Enter a number");
            numbers[i] =sc.nextInt();
        }
        for(int i=0; i<numbers.length; i++){
            System.out.println("You have entered "+numbers[i]);
        }*/

        /*+
        int[] numbers = new int[5];

        int a;
        for (a = 0; a < 5; a++) {
            System.out.println("Enter a number ");
            numbers[a] = sc.nextInt();
        }

        int sum = 0;
        int max =numbers[0];

        for(int i=0; i<numbers.length; i++) {
            sum += numbers[i];

            if (numbers[i]>max){
                max = numbers[i];
            }
        }
        System.out.println("the sum is "+sum);
        System.out.println("the max is "+max);
        */
        int[] numbers = new int[5];

        int a;
        for (a = 0; a < 5; a++) {
            System.out.println("Enter a number ");
            numbers[a] = sc.nextInt();
        }

        int sum = 0;
        double average=0;
        int max =numbers[0];

        for(int i=0; i<numbers.length; i++) {
            sum += numbers[i];

            if (numbers[i]>max){
                max = numbers[i];
            }
        }
        System.out.println("the sum is "+sum);
        System.out.println("the max is "+max);

         average=  (double) sum / numbers.length;
        System.out.println("The average is "+average);
    }
}
