import java.util.Scanner;

public class Count {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers to count how many numbers are even and odd");
        int numbers=sc.nextInt();
        int count1=0;
        int count2=0;

        for(int i =1; i<=numbers; i++){
            if(i %2==0){
                count1++;
            }else {
                count2++;
            }
        }
        System.out.println("The "+count1+" are even numbers");
        System.out.println("The "+count2+" are odd numbers");
        System.out.println("Total: "+(count1 + count2));
    }
}
