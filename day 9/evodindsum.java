import java.util.Scanner;

public class evodindsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 5 numbers: ");

        int evenSum = 0, oddSum = 0;

        for (int i = 0; i < 5; i++) {
            int num = sc.nextInt();

            if (i % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }

        System.out.println("Difference = " + (evenSum - oddSum));
    }
}