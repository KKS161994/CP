public class CoinChange2 {

    int change(int amount, int[] coins) {
        // Implement your solution.
        return change(amount, coins, 0, 0);
    }

    int change(int amount, int[] coins, int i, int sum) {
        if (sum >= amount) {
            if (sum == amount)
                return 1;
            return 0;
        }
        if (coins[i] < amount - sum) {
            return change(amount, coins, i + 1, sum + coins[i]);
        }
        return change(amount, coins, i + 1, sum);
    }

    int changev2(int amount, int[] coins, int i, int sum,int[][] dp) {
       if (sum >= amount) {
            if (sum == amount)
              return dp[i][sum] =  1;
            return dp[i][sum] =  0;
        }
        if(dp)
        
        if (coins[i] < amount - sum) {
            return change(amount, coins, i + 1, sum + coins[i]);
        }
        return change(amount, coins, i + 1, sum);
    }

    public static void main(String[] args) {
        CoinChangeII sol = new CoinChangeII();

        System.out.println(
                sol.change(5, new int[] { 1, 2, 5 })); // Expected: 4

        System.out.println(
                sol.change(3, new int[] { 2 })); // Expected: 0

        System.out.println(
                sol.change(10, new int[] { 10 })); // Expected: 1

        System.out.println(
                sol.change(0, new int[] { 1, 2, 5 })); // Expected: 1

        System.out.println(
                sol.change(4, new int[] { 1, 2, 3 })); // Expected: 4

        System.out.println(
                sol.change(10, new int[] { 2, 5, 3, 6 })); // Expected: 5

        System.out.println(
                sol.change(100, new int[] { 1 })); // Expected: 1
    }
}