class Solution {

    int[][] dp;
    int[] suffix;

    public int stoneGameII(int[] piles) {
        int n = piles.length;

        suffix = new int[n + 1];

        for(int i = n - 1; i >= 0; i--){
            suffix[i] = piles[i] + suffix[i + 1];
        }

        dp = new int[n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = -1;
            }
        }

        return solve(piles, 0, 1);
    }

    public int solve(int[] piles, int i, int M){

        if(i + 2 * M >= piles.length){
            return suffix[i];
        }

        if(dp[i][M] != -1){
            return dp[i][M];
        }

        int best = 0;

        for(int X = 1; X <= 2 * M; X++){
            int opponent = solve(piles, i + X, Math.max(M,X));

            int myStones = suffix[i] - opponent;

            best = Math.max(best, myStones);
        }

        dp[i][M] = best;

        return best;
    }
}