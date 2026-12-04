import java.util.Arrays;

/***
 * 
 * Senior Software Engineer (SSE) invariant
 * dp[i][w] always represents the maximum achievable value using a subset of the
 * first i items without exceeding capacity w.
 * 
 * Each item can be selected at most once.
 * 
 * Total selected weight never exceeds w.
 * 
 * All previous-row states are computed before processing the current row.
 * 
 * Staff Engineer invariant
 * Before processing item i, every state in dp[i-1] contains the optimal
 * solution for its corresponding capacity.
 * 
 * After processing item i, every state in dp[i] remains optimal because every
 * feasible subset belongs to exactly one of two mutually exclusive and
 * collectively exhaustive categories:
 * 
 * Subsets excluding item i.
 * 
 * Subsets including item i.
 * 
 * Taking the maximum of these two possibilities preserves optimality.
 * 
 * 
 * KnapSack01
 */
public class KnapSack01 {

    int[] weights, values;

    int solve(int i, int W) {
        if (w <= 0)
            return 0;

        int exclude = solve(i + 1, W);
        int include = 0;
        if (weight[i] <= W) {
            include = values[i] + solve(i + 1, W - weights[i]);
        }

        return Math.max(exclude, include);
    }

    int[][] dp;

    int solvev2(int i, int W) {
        dp = new int[weights.length][W + 1];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return solveV2(0, W);
    }

    int solveV2(int i, int W) {
        if (i == weights.length || W == 0)
            return 0;

        if (dp[i][W] != -1)
            return dp[i][W];

        int exclude = solveV2(i + 1, W);
        int include = 0;

        if (weights[i] <= W) {
            include = values[i]
                    + solveV2(i + 1, W - weights[i]);
        }

        return dp[i][W] = Math.max(exclude, include);
    }

    int solveV3(int W) {
        int include, exclude;
        int n = values.length;
        int[][] dp = new int[n + 1][w + 1];

        for (int i = 1; i < n; i++) {
            for (int w = 1; w < W; w++) {
                dp[i][w] = dp[i - 1][w];

                if (weights[i - 1] <= W)
                    dp[i][w] = Math.max(dp[i][w], value[i - 1] + dp[i - 1][w - weights[i - 1]]);

            }

        }
        return dp[n][W];
    }

    int solveV4(int W) {
        int[] dp = new int[W + 1];
        for (int i = 1; i <= values.length; i++) {
            for (int w = W; w >= 1; w--) {
                if (weights[i - 1] <= w)
                    dp[w] = Math.max(dp[w], values[i - 1] + dp[w - weights[i - 1]]);
            }
        }

        return dp[W];
    }
}
