import java.util.Scanner;

public class Temperature {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] temp=new int[7];
        String[] days={"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
        int max;
        int min;
        int sum;
        double aver;
        int below=0;
        int above=0;
        int maxIndex=0;
        int minIndex=0;

        for(int i=0; i<temp.length; i++){
            System.out.println(days[i]+"'s Temperature");
            temp[i]=sc.nextInt();
        }
        max=temp[0];
        min=temp[0];
        sum=temp[0];
        if(temp[0] > 30) above++;
        if(temp[0] < 18) below++;

        //Find highest, lowest and average
        for(int i=1; i<temp.length; i++){
            if(max<temp[i]) {
                max = temp[i];
                maxIndex = i;
            }
            if(min>temp[i]) {
                min = temp[i];
                minIndex = i;
            }
            sum +=temp[i];

            if(temp[i]>30){
                above++;
            }
            if(temp[i]<18){
                below++;
            }
        }aver=(double)sum/temp.length;
        System.out.println("Maximum Temperature on "+days[maxIndex]+" was "+max);
        System.out.println("Minimum Temperature on "+days[minIndex]+" was "+min);
        System.out.println("Average temperature of the week is "+aver);
        System.out.println("Temperature above 30C is "+above+" Hours");
        System.out.println("Temperature below 18C is "+below+" Hours");
    }
}
