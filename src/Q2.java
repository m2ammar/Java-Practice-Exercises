import java.util.Scanner;

public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length (in meters)");
        int length=sc.nextInt();

        System.out.println("Enter width (in meters)");
        int width=sc.nextInt();

        int result = calculateArea(length, width);
        System.out.println("The area required is "+result);
    }

    public static int calculateArea(int length, int width){
        int area=length*width;
        return area;
    }
}
