public class CoinChangeII {

        public int change(int amount, int[] coins) {
                // Implement your solution.

                int dp[][] = new int[coins.length + 1][amount + 1];
                int index = 0;
                for (index = 0; index <= amount + 1; index++) {
                        dp[0][index] = 0;
                }
                for (index = 0; index <= amount + 1; index++) {
                        dp[0][index] = 0;
                }

                for(index = 1 ;index < coins.length+1;index++){
                        
                }
                return 0;
        }

        public static void main(String[] args) {
                CoinChangeII sol = new CoinChangeII();

                System.out.println(sol.change(
                                5, new int[] { 1, 2, 5 })); // 4

                System.out.println(sol.change(
                                3, new int[] { 2 })); // 0

                System.out.println(sol.change(
                                10, new int[] { 10 })); // 1

                System.out.println(sol.change(
                                0, new int[] { 1, 2, 5 })); // 1

                System.out.println(sol.change(
                                4, new int[] { 1, 2, 3 })); // 4

                System.out.println(sol.change(
                                10, new int[] { 2, 5, 3, 6 })); // 5

                System.out.println(sol.change(
                                100, new int[] { 1 })); // 1

                System.out.println(sol.change(
                                7, new int[] { 2, 4, 6 })); // 0

                System.out.println(sol.change(
                                5, new int[] { 5, 2, 1 })); // 4

                System.out.println(sol.change(
                                1, new int[] { 2, 3, 5 })); // 0
        }
}
