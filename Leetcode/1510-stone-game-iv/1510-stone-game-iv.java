class Solution {
    public boolean winnerSquareGame(int n) {
        // dp[i] indicates if the player with 'i' stones remaining can win
        boolean[] dp = new boolean[n + 1];
        
        for (int i = 1; i <= n; i++) {
            // Try all possible square choices k^2 <= i
            for (int k = 1; k * k <= i; k++) {
                if (!dp[i - k * k]) {
                    dp[i] = true;
                    break; // Early exit: found a move that forces opponent into a losing state
                }
            }
        }
        
        return dp[n];
    }
}
