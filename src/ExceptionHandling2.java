import java.util.Scanner;

public class ExceptionHandling2 {
    public static void main(String[] args) {
        System.out.println(div(3, 0));
    }

    public static double div(double a, double b) {
        return a / b;
    }
}
