class Solution {
    int n;
    int[] score;
    int[] pre;
    int[] dp;
    int fullMask;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;

        pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        fullMask = (1 << n) - 1;

        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return dfs(0);
    }

    private int dfs(int mask) {
        // All nodes processed
        if (mask == fullMask) {
            return 0;
        }

        if (dp[mask] != -1) {
            return dp[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Already processed
            if ((mask & (1 << i)) != 0) {
                continue;
            }

            // Prerequisites not satisfied
            if ((mask & pre[i]) != pre[i]) {
                continue;
            }

            int profit = score[i] * pos
                       + dfs(mask | (1 << i));

            ans = Math.max(ans, profit);
        }

        return dp[mask] = ans;
    }
}