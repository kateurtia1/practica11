package Ex13;

import java.util.Scanner;

public class OddPositionPrinter {
    private static Scanner scanner = new Scanner(System.in);

    public static void printOddPositions() {
        printOddPositionsHelper(1); // начинаем с первой позиции
        scanner.close();
    }

    private static void printOddPositionsHelper(int position) {
        int num = scanner.nextInt();

        if (num == 0) {
            return;
        }

        if (position % 2 != 0) {
            System.out.print(num + " ");
        }

        printOddPositionsHelper(position + 1);
    }
}
