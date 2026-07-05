import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
     int[] num=new int[5];
     int large;
     int small;
     int even=0;
     int odd=0;

     for (int i=0; i<num.length; i++){
         System.out.println("Enter a number");
         num[i]=sc.nextInt();
     }
     large=num[0];
     small=num[0];

        for (int j : num) {
            if (large < j) large = j;
            if (small > j) small = j;

            if (j % 2 == 0) {
                even++;
            } else {
                odd++;
            }

        }
        System.out.println("The largest number is "+large);
        System.out.println("The Smallest number is "+small);
        System.out.println("Total Even Numbers "+even);
        System.out.println("total Odd Numbers "+odd);
    }
}
