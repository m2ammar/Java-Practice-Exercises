import java.util.Scanner;

public class SmallNLargest {

    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter 5 no.");

            int[] num =new int[5];

            for(int i=0; i<num.length; i++){
                num[i] = sc.nextInt();
            }
            int max = num[0];
            int min = num[0];

             for(int i=1; i<num.length; i++){
                if (num[i] > max){
                    max = num[i];
                 }
                 if (num[i] < min){
                     min = num[i];
                 }
             }
        System.out.println("The maximum No. is: "+ max);
        System.out.println("The minimum No. is: "+min);

    }

}
