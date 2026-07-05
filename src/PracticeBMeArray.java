import java.util.Scanner;

public class PracticeBMeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] seats = {1, 0, 1, 1, 0, 0, 1, 0, 0, 0};
        int[] group = new int[3];

        for (int i = 0; i < group.length; i++) {
            System.out.println("Enter number to book seats");
            group[i] = sc.nextInt();
        }
        int result = findSeats(seats, group);

        if (result == -1) {
            System.out.println("No Seat Available");
        } else {
            System.out.print("Your booked seats are ");
            for (int i = result; i < result + group.length; i++) {
                System.out.print(i + "  ");
                seats[i] = 1;
            }
        }

    }

    public static int findSeats(int[] seats, int[] group) {
        for (int i = 0; i <=seats.length - group.length; i++) {
            if (seats[i] == 0) {
                if (seats[i + 1] == 0) {
                    if (seats[i + 2] == 0) {
                        return i;
                    }
                }
            }
        }
        return -1;
    }
}