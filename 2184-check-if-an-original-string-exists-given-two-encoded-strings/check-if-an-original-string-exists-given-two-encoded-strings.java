class Solution {

    String s1, s2;
    int n, m;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {

        // Base case
        if (i == n && j == m)
            return diff == 0;

        if (dp[i][j][diff + 1000] != null)
            return dp[i][j][diff + 1000];

        // Case 1: Process digits in s1
        if (diff <= 0) {
            int num = 0;

            for (int k = i; k < n &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, diff + num))
                    return dp[i][j][diff + 1000] = true;
            }
        }

        // Case 2: Process digits in s2
        if (diff >= 0) {
            int num = 0;

            for (int k = j; k < m &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, diff - num))
                    return dp[i][j][diff + 1000] = true;
            }
        }

        // Case 3: s1 has extra wildcards
        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1))
                return dp[i][j][diff + 1000] = true;
        }

        // Case 4: s2 has extra wildcards
        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1))
                return dp[i][j][diff + 1000] = true;
        }

        // Case 5: Both strings are aligned
        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0))
                return dp[i][j][diff + 1000] = true;
        }

        return dp[i][j][diff + 1000] = false;
    }
}