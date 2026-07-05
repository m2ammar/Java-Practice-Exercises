import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many Students are there: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine();

        char option;
        do {
            System.out.println("Enter your name: ");
            String name = scanner.nextLine();

            System.out.println("Enter your  Roll number: ");
            int rollNum = scanner.nextInt();

            System.out.println("Enter your marks of Programming: ");
            double pfMark = scanner.nextDouble();

            System.out.println("Enter your marks of Maths: ");
            double mathsMarks = scanner.nextDouble();

            System.out.println("Enter your marks of Urdu: ");
            double urduMarks = scanner.nextDouble();

            double total = pfMark + mathsMarks + urduMarks;
            double percentage = (total / 300)* 100;

            System.out.println("=====================================");
            System.out.println("        Student Report Card         ");
            System.out.println("====================================");
            System.out.println("Name: " + name);
            System.out.println("Roll Number: " + rollNum);
            System.out.println("Class: 12");
            System.out.println("Group: Computer Science");
            System.out.println("====================================");
            System.out.println("   Subject      |       Marks      |");
            System.out.println("                |  Total  | Obtain |");
            System.out.println("Mathematics     |  100    | " + mathsMarks + "   |");
            System.out.println("Programming     |  100    | " + pfMark + "   |");
            System.out.println("Urdu            |  100    | " + urduMarks + "   |");

            String gradeValue ="Invalid";
            if (percentage <= 50) {
                gradeValue = "Fail";
            } else if (percentage >= 50 && percentage <= 59) {
                gradeValue="D";
            } else if (percentage>= 60 && percentage <= 69) {
                gradeValue="C";
            } else if (percentage >= 70 && percentage <= 79) {
                gradeValue="B";
            } else if (percentage >= 80 && percentage <= 89) {
                gradeValue="A";
            } else if (percentage >= 90 && percentage <= 100) {
                gradeValue="A*";
            }
            System.out.println("====================================");
            System.out.println("Grade = " + gradeValue+"     Total = " + total);
            System.out.println("====================================");
            System.out.println("If you want to Continue press Y or for  Exit press N");
            option = scanner.next().charAt(0);
            scanner.nextLine();


        }while(option == 'Y' || option =='y');
        System.out.println("Program ended. Goodbye!");

    }
}