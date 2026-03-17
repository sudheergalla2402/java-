import java.util.Scanner;

public class LongestPalindromeSubsequence {
    public int longestPalindromeSubsequence(String s) {
        String r = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int m = n; // since reverse
        int[][] dp = new int[n + 1][m + 1];
        // Explicit base cases
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = 0;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i - 1) == r.charAt(j - 1))
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        try (Scanner Sc = new Scanner(System.in)) {
            System.out.print("Enter the string: ");
            String s = Sc.nextLine();
            LongestPalindromeSubsequence obj = new LongestPalindromeSubsequence();
            int result = obj.longestPalindromeSubsequence(s);
            System.out.println("Length of Longest Palindromic Subsequence: " + result);
        }
    }
}
