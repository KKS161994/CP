// 

import java.util.HashSet;

/***
 * 1: Reusing the same cell is not permitted
 * 2: Are we allowed rotation around boundaries ie going from right to left or
 * top to bottom
 * 3: SAme character multiple use not allowed
 * 4: For given arra if word is empty then what
 * 5: If input array and wod both are empty
 * 6: Are we supporting multithreading
 * 
 * Starting with DFS for now
 */
public class Wordsearch {
    private final int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

    public boolean exist(char[][] board, String word) {
        // Implement your solution.
        int rows = board.length;
        int columns = board[0].length;
        HashSet<String> visited = new HashSet<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                visited.clear();
                if (validateForIndex(board, i, j, visited, 0, word))
                    return true;
            }
        }
        return false;
    }

    private boolean validateForIndex(char[][] board, int row, int col,
            HashSet<String> visited, int currentIndex,
            String word) {
        if (currentIndex == word.length())
            return true;

        if (visited.contains(getFormedWord(row, col)))
            return false;

        if (word.charAt(currentIndex) != board[row][col]) 
            return false;
        
        visited.add(getFormedWord(row, col));

        boolean result = false;
        for (int[] direction : directions) {
            int newI = row + direction[0];
            int newJ = col + direction[1];
            if (isValid(newI, newJ, board.length, board[0].length)) {
                result = result || validateForIndex(board, newI, newJ, visited, currentIndex + 1, word);
            }
        }
        visited.remove(getFormedWord(row, col));
        return result;

    }

    private boolean isValid(int row, int col, int rows, int cols) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    private String getFormedWord(int i, int j) {
        return i + "," + j;
    }

    public static void main(String[] args) {
        Wordsearch sol = new Wordsearch();

        char[][] board = {
                { 'A', 'B', 'C', 'E' },
                { 'S', 'F', 'C', 'S' },
                { 'A', 'D', 'E', 'E' }
        };

        System.out.println(sol.exist(board, "ABCCED"));
        // Expected: true

        System.out.println(sol.exist(board, "SEE"));
        // Expected: true

        System.out.println(sol.exist(board, "ABCB"));
        // Expected: false

        System.out.println(sol.exist(board, "A"));
        // Expected: true

        System.out.println(sol.exist(board, "Z"));
        // Expected: false

        System.out.println(sol.exist(
        new char[][] { { 'A' } }, "AA"));
        // Expected: false

        System.out.println(sol.exist(
        new char[][] { { 'A', 'B' }, { 'C', 'D' } }, "AD"));
        // Expected: false

        System.out.println(sol.exist(
        new char[][] { { 'A', 'A' }, { 'A', 'A' } }, "AAAA"));
        // Expected: true

        System.out.println(sol.exist(
        new char[][] { { 'A', 'A' }, { 'A', 'A' } }, "AAAAA"));
        // Expected: false
    }
}