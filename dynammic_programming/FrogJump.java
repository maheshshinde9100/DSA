package dynammic_programming;
import java.util.*;
class FrogJump {
    public int frogJump(int[] heights) {
        int n = heights.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return solve(n - 1, heights, dp);
    }

    private int solve(int i, int[] heights, int[] dp) {
        if (i == 0) return 0; 
        if (dp[i] != -1) return dp[i];

        int oneStep = solve(i - 1, heights, dp) + Math.abs(heights[i] - heights[i - 1]);
        int twoStep = Integer.MAX_VALUE;
        if (i > 1) {
            twoStep = solve(i - 2, heights, dp) + Math.abs(heights[i] - heights[i - 2]);
        }

        return dp[i] = Math.min(oneStep, twoStep);
    }
}
