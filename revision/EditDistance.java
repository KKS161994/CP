/***
 * 
 * Question 3 — Edit Distance (LC 72)
 * Difficulty: Medium
 * Interview time limit: 25 minutes
 * Problem statement
 * Given two strings word1 and word2, return the minimum number of operations
 * required to convert word1 into word2.
 * 
 * You are permitted three operations:
 * - Insert a character.
 * - Delete a character.
 * - Replace a character.
 * Each operation costs one unit.
 * Example 1
 * word1 = "horse"
 * word2 = "ros"
 * 
 * Output: 3
 * 
 * 
 * Explanation:
 * horse → rorse (replace 'h' with 'r')
 * rorse → rose (delete 'r')
 * rose → ros (delete 'e')
 * 
 * 
 * Example 2
 * word1 = "intention"
 * word2 = "execution"
 * 
 * Output: 5
 * 
 * 
 * Example 3
 * word1 = ""
 * word2 = "abc"
 * 
 * Output: 3
 * 
 * 
 * Constraints
 * - 0 <= word1.length(), word2.length() <= 500
 * - Both strings consist of lowercase English letters.
 * - Either or both strings can be empty.
 * - Neither string is null.
 * - All three operations have equal cost.
 * EditDistance
 */

import java.util.Arrays;

/***
 * ab ba = 2
 * ab bac = delete b change c to b
 * so at any index we have three operation
 * if chars are equal do nothing
 * if chars are not equal there can be three operation - add character before
 * this
 * delete this char or replace
 * 
 * ca
 * cba
 * 
 * EditDistance
 * 
 * Condition dp[i][j]
 * Characters match dp[i][j] = dp[i-1][j-1]
 * Insert dp[i][j] = dp[i-1][j-1]+1
 * Delete ?
 * Replace ?
 */

public class EditDistance {
    int editDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length(), max = 0;
        if (m == 0 || n == 0)
            return m == 0 ? n : m;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = Math.max(dp[i][j], 1 + dp[i - 1][j - 1]);
                    System.out.println("Char is " + word1.charAt(i - 1));
                    continue;
                }
                max = Math.max(dp[i][j - 1], dp[i - 1][j]);
                dp[i][j] = Math.max(max, dp[i][j]);

            }
        }
        max = m > n ? m : n;
        return max - dp[m][n];
    }

    // Invariant: dp[i][j] represents the minimum operations required to transform
    // the first i characters of word1 into the first j characters of word2.
    int editDistancev1(String word1, String word2) {
        int m = word1.length(), n = word2.length(), i, j;
        int[][] dp = new int[m + 1][n + 1];
        dp[0][0] = 0;
        for (i = 1; i <= m; i++) {
            dp[i][0] = i;
        }
        for (j = 1; j <= n; j++) {
            dp[0][j] = j;
        }

        for (i = 1; i <= m; i++) {
            for (j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                    continue;
                }

                int replace = 1 + dp[i - 1][j - 1];
                int insert = 1 + dp[i][j - 1]; // insertion is on post element
                int delete = 1 + dp[i - 1][j]; // deletion o current elemnt

                dp[i][j] = Math.min(replace, Math.min(insert, delete));
            }
        }

        return dp[m][n];

    }

    

    int editDistanceV3(String word1, String word2) {
        if (word1.equals(word2))
            return 0;
        return edV3(word1, word2, 0, 0);
    }

    

    int edV3(String word1, String word2, int i, int j) {
        if (i == word1.length())
            return word2.length() - j;
        if (j == word2.length())
            return word1.length() - i;
        if (word1.charAt(i) == word2.charAt(j))
            return edV3(word1, word2, i + 1, j + 1);

        int replace = 1 + edV3(word1, word2, i + 1, j + 1);
        int add = 1 + edV3(word1, word2, i, j + 1);
        int delete = 1 + edV3(word1, word2, i + 1, j);

        return Math.min(replace, Math.min(add, delete));
    }

    int editDistanceV3WithDp(String word1, String word2) {
        if (word1.equals(word2))
            return 0;
        int[][] dp = new int[word1.length()+1][word2.length()+1];
        dp[0][0] = 0;
        int i;
        for(int[] row:dp){
            Arrays.fill(dp, -1);
        }

        for(i = 0;i<word1.length();i++)
            dp[i][0] = i;
        for(i = 0;i<word2.length();i++)
            dp[0][i] = i;
        return edV3(word1, word2, 0, 0,dp);
    }

    int edV3WithDp(String word1, String word2, int i, int j,int[][] dp) {
        if (i == word1.length())
            return word2.length() - j;
        if (j == word2.length())
            return word1.length() - i;

        if(dp[i+1][j+1]!=-1) return dp[i+1][j+1]; 
        if (word1.charAt(i) == word2.charAt(j))
            return dp[i+1][j+1] = edV3(word1, word2, i + 1, j + 1);

        int replace = 1 + edV3(word1, word2, i + 1, j + 1);
        int add = 1 + edV3(word1, word2, i, j + 1);
        int delete = 1 + edV3(word1, word2, i + 1, j);

        return dp[i+1][j+1]= Math.min(replace, Math.min(add, delete));
    }



    public static void main(String[] args) {
        EditDistance ed = new EditDistance();
        System.out.print(ed.editDistancev1("intention", "execution"));
    }

}
