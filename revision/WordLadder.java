/***
 * ## Question 3 — Word Ladder (LeetCode 127)



Hard

Graph / String Transformation



Interview: Amazon SDE3 / Uber Senior SWE\
Target time: 25–30 minutes

### Problem statement

You are given two words, `beginWord` and `endWord`, and a list of strings `wordList`.

A transformation sequence must satisfy these rules:

1. Only one letter can be changed at a time.
2. Each intermediate word must exist in `wordList`.
3. The sequence starts with `beginWord` and ends with `endWord`.
4. All words contain lowercase English letters and have the same length.

Return the number of words in the shortest transformation sequence, including both the starting and ending words.

Return `0` if no valid transformation sequence exists.

### Example 1

Input:

```
beginWord = "hit"
endWord   = "cog"

wordList = ["hot", "dot", "dog", "lot", "log", "cog"]
```

Output: `5`

Explanation:

```
hit → hot → dot → dog → cog
```

### Example 2

Input:

```
beginWord = "hit"
endWord   = "cog"

wordList = ["hot", "dot", "dog", "lot", "log"]
```

Output: `0`

There is no valid transformation sequence because `cog` is not in the dictionary.

### Constraints

- `1 ≤ beginWord.length ≤ 10`
- `1 ≤ wordList.length ≤ 5000`
- All words have the same length.
- All words contain lowercase English letters.
- `beginWord != endWord`
- `wordList` contains no duplicates.

## Java skeleton and test harness

```

import java.util.*;

public class WordLadder {

    public int ladderLength(
            String beginWord,
            String endWord,
            List<String> wordList) {

        // Implement independently
        return 0;
    }

    public static void main(String[] args) {
        WordLadder solution = new WordLadder();

        System.out.println(solution.ladderLength(
            "hit", "cog",
            Arrays.asList("hot", "dot", "dog",
                          "lot", "log", "cog")
        )); // Expected: 5

        System.out.println(solution.ladderLength(
            "hit", "cog",
            Arrays.asList("hot", "dot", "dog",
                          "lot", "log")
        )); // Expected: 0

        System.out.println(solution.ladderLength(
            "a", "c",
            Arrays.asList("a", "b", "c")
        )); // Expected: 2

        System.out.println(solution.ladderLength(
            "hot", "dog",
            Arrays.asList("hot", "dog", "dot")
        )); // Expected: 3

        System.out.println(solution.ladderLength(
            "abc", "xyz",
            Arrays.asList("abx", "axx", "xyz")
        )); // Expected: 0

        System.out.println(solution.ladderLength(
            "red", "tax",
            Arrays.asList("ted", "tex", "red",
                          "tax", "tad", "den",
                          "rex", "pee")
        )); // Expected: 4
    }
}

```

### Interview instructions

Start with your clarifying questions and proposed approach, then implement the solution yourself.

I won't provide algorithmic hints unless you request them. After your implementation, I'll evaluate correctness, complexity, invariants, and edge cases.

We'll keep revision and productionization for the later phases of today's session, as agreed.

Your turn.
 * 
 * 
 * WorldLadder
 */

// Clarification
/**
 * 
1: Can we assume begin word may not be in dictionary
2: WE are sure that end word will be in dictionary
3: Can dictionary be empty
4: Can begin and end word length eb different 
5: Does case sensitive matter
6: Does the sequence length count words or transformations? It counts words. For example, hit → hot → dot has length 3, not 2.
7: Are duplicate dictionary entries possible? No. wordList contains unique words.
 */

import java.util.*;

public class WordLadder {
    class Node {
        String word;
        int count = 0;

        Node(String word, int count) {
            this.word = word;
            this.count = count;
        }
    }

    public int ladderLength(
            String beginWord,
            String endWord,
            List<String> wordList) {
        if (beginWord.length() != endWord.length())
            return 0;
        int minCount = Integer.MAX_VALUE;
        Map<String, List<String>> graph = new HashMap<>();
        graph.putIfAbsent(beginWord, findMatchingWord(beginWord, wordList));
        for (String item : wordList) {
            graph.putIfAbsent(item, findMatchingWord(item, wordList));
        }
        if (!graph.containsKey(endWord))
            return 0;
        Queue<Node> wordQueue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        wordQueue.offer(new Node(beginWord, 0));
        while (!wordQueue.isEmpty()) {
            Node wordNode = wordQueue.poll();
            String word = wordNode.word;
            int count = wordNode.count;
            if (visited.contains(word))
                continue;
            visited.add(word);

            for (String item : graph.get(word)) {
                if (item.equals(endWord))
                    return count+2;
                if (!visited.contains(item)) {
                    wordQueue.add(new Node(item, count + 1));
                }
            }
        }
        return 0;
    }

    private List<String> findMatchingWord(String word, List<String> wordList) {
        List<String> result = new ArrayList<>();
        for (String item : wordList) {
            if (matchWord(word, item))
                result.add(item);
        }
        return result;

    }

    private boolean matchWord(String word1, String word2) {
        int difference = 0;
        int length = word1.length();
        if (length != word2.length())
            return false;

        for (int i = 0; i < length; i++) {
            if (word1.charAt(i) != word2.charAt(i))
                difference++;
            if (difference > 1)
                return false;
        }
        if (difference == 1)
            return true;
        return false;
    }

    public static void main(String[] args) {
        WordLadder solution = new WordLadder();

        System.out.println(solution.ladderLength(
                "hit", "cog",
                Arrays.asList("hot", "dot", "dog",
                        "lot", "log", "cog"))); // Expected: 5

        System.out.println(solution.ladderLength(
                "hit", "cog",
                Arrays.asList("hot", "dot", "dog",
                        "lot", "log"))); // Expected: 0

        System.out.println(solution.ladderLength(
                "a", "c",
                Arrays.asList("a", "b", "c"))); // Expected: 2

        System.out.println(solution.ladderLength(
                "hot", "dog",
                Arrays.asList("hot", "dog", "dot"))); // Expected: 3

        System.out.println(solution.ladderLength(
                "abc", "xyz",
                Arrays.asList("abx", "axx", "xyz"))); // Expected: 0

        System.out.println(solution.ladderLength(
                "red", "tax",
                Arrays.asList("ted", "tex", "red",
                        "tax", "tad", "den",
                        "rex", "pee"))); // Expected: 4
    }
}
