import java.util.Scanner;

public class Table {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print it's Table");
        int num=sc.nextInt();
        int multiply=0;

        for(int i=1; i<=10; i++){
            multiply= num*i;
            System.out.println(num+" X "+i+" = "+multiply);
        }
    }
}
