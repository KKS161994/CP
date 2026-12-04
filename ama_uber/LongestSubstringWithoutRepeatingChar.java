import java.util.HashMap;
import java.util.Map;

class LongestSubstringWithoutRepeatingChar {
    public static void main(String args[]) {
        String s = "hello how are you";
        Map<Character, Integer> lastIndexes = new HashMap<>();
        int i = 0, j = 0, n = s.length(), len = 0;
        while (j < n) {
            char current = s.charAt(j);
            if (!lastIndexes.containsKey(current) || lastIndexes.get(current) < i) {
                lastIndexes.put(current, j);
                len = Math.max(len, j - i + 1);
            } else {
                i = lastIndexes.get(current) + 1;
                lastIndexes.put(current, j);
            }
            j++;
        }
    }

    public static int longestSWRC(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int len = 0;
        int left = 0, right = 0;

        while (right < s.length()) {
            char current = s.charAt(right);
            if (lastSeen.computeIfAbsent(current, k -> -1) >= left) {
                left = lastSeen.get(current) + 1;
            }
            len = Math.max(len, right - left + 1);
            lastSeen.put(current, right++);

        }
        return max;
    }
}