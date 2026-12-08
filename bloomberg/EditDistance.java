// Can word 2 be empty and word 1 be non empty
//  Can there be case senetitiy
// What if word 1 is empty and word 2 is not 
// TC O(wor1.length * word2.length)

public class EditDistance {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length() + 1][word2.length() + 1];
        int index = 0, colIndex = 0;
        for (index = 0; index <= word1.length(); index++) {
            dp[index][0] = index;
        }

        for (index = 0; index <= word2.length(); index++) {
            dp[0][index] = index;
        }

        for (index = 1; index <= word1.length(); index++) {
            for (colIndex = 1; colIndex <= word2.length(); colIndex++) {
                if (word1.charAt(index-1) == word2.charAt(colIndex-1)) {
                    dp[index][colIndex] = dp[index - 1][colIndex - 1];
                    continue;
                }
                int insert = dp[index][colIndex - 1];
                int replace = dp[index - 1][colIndex - 1];
                int del = dp[index - 1][colIndex];
                dp[index][colIndex] = Math.min(replace, Math.min(insert, del))+1;

            }
        }

        return dp[word1.length()][word2.length()];
    }

    public static void main(String[] args) {
        EditDistance sol = new EditDistance();

        System.out.println(sol.minDistance(
                "horse", "ros")); // 3

        System.out.println(sol.minDistance(
                "intention", "execution")); // 5

        System.out.println(sol.minDistance(
                "", "abc")); // 3

        System.out.println(sol.minDistance(
                "abc", "")); // 3

        System.out.println(sol.minDistance(
                "", "")); // 0

        System.out.println(sol.minDistance(
                "abc", "abc")); // 0

        System.out.println(sol.minDistance(
                "abc", "bca")); // 2

        System.out.println(sol.minDistance(
                "kitten", "sitting")); // 3

        System.out.println(sol.minDistance(
                "ab", "ba")); // 2
    }
}