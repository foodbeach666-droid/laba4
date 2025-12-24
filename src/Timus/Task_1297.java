package Timus;

import java.util.Scanner;
public class Task_1297 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        scanner.close();
        String longestPalindrome = findLongestPalindrome(input);
        System.out.println(longestPalindrome);
    }
    private static String findLongestPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        int start = 0;
        int maxLength = 1;

        for (int center = 0; center < s.length(); center++) {
            int len1 = expandAroundCenter(s, center, center);
            int len2 = expandAroundCenter(s, center, center + 1);

            int currentMax = Math.max(len1, len2);

            if (currentMax > maxLength) {
                maxLength = currentMax;
                start = center - (currentMax - 1) / 2;
            }
        }
        return s.substring(start, start + maxLength);
    }
    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}
