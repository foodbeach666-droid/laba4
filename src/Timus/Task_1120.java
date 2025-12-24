package Timus;

import java.util.Scanner;
public class Task_1120 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long S = scanner.nextLong();
        scanner.close();

        long maxN = (long) Math.sqrt(2 * S) + 1;
        long A = -1, N = -1;

        for (long n = maxN; n >= 1; n--) {
            if ((2 * S) % n != 0) {
                continue;
            }
            long twoA = (2 * S) / n - n + 1;
            if (twoA > 0 && twoA % 2 == 0) {
                A = twoA / 2;
                N = n;
                break;
            }
        }

        System.out.println(A + " " + N);
    }
}

