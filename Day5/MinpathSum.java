class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        int[][] dp = new int[n][m];
        System.arraycopy(matrix[0], 0, dp[0], 0, m);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int up = dp[i - 1][j];
                int upleft = (j > 0) ? dp[i - 1][j - 1] : Integer.MAX_VALUE;
                int upright = (j < m - 1) ? dp[i - 1][j + 1] : Integer.MAX_VALUE;

                dp[i][j] = Math.min(up, Math.min(upleft, upright)) + matrix[i][j];
            }
        }

        int min = Integer.MAX_VALUE;
        for (int j = 0; j < m; j++)
            min = Math.min(min, dp[n - 1][j]);

        return min;
    }
}
