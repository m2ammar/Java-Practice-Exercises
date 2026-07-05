import java.util.Scanner;

public class SumOfNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers");
        int nums=sc.nextInt();
        int sum=0;

        for(int i=1; i<=nums; i++){
           sum=sum +i;
        }
        System.out.println(sum);
    }
}
