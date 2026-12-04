import java.util.*;

public class TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {

        // Your implementation
        Map<Integer, Integer> oldSumCounts = new HashMap<>();
        Map<Integer, Integer> newSumCounts = new HashMap<>();
        int i = 0, result = 0, sum, count, positiveSum = nums[0], negativeSum = -1 * nums[0];
        oldSumCounts.merge(positiveSum, 1, Integer::sum);
        oldSumCounts.merge(negativeSum, 1, Integer::sum);
        for (i = 1; i < nums.length; i++) {
            int num = nums[i];

            for (Map.Entry<Integer, Integer> entry : oldSumCounts.entrySet()) {
                sum = entry.getKey();
                count = entry.getValue();
                positiveSum = sum + num;
                negativeSum = sum - num;

                newSumCounts.merge(positiveSum, count, Integer::sum);
                newSumCounts.merge(negativeSum, count, Integer::sum);
            }

            // oldSumCounts.clear();
            // oldSumCounts.putAll(newSumCounts);
            // newSumCounts.clear();

            Map<Integer, Integer> temp = oldSumCounts;
            oldSumCounts = newSumCounts;
            newSumCounts = temp;
            newSumCounts.clear();
        }

  

        return oldSumCounts.get(target);
    }

    public static void main(String[] args) {

        // // Expected: 5
        // System.out.println(findTargetSumWays(
        // new int[] { 1, 1, 1, 1, 1 }, 3));

        // // Expected: 2
        // System.out.println(findTargetSumWays(
        // new int[] { 1, 2, 3 }, 0));

        // // Expected: 1
        // System.out.println(findTargetSumWays(
        // new int[] { 1 }, 1));

        // // Expected: 0
        // System.out.println(findTargetSumWays(
        // new int[] { 1, 2, 3 }, 10));

        // Expected: 4
        System.out.println(findTargetSumWays(
                new int[] { 0, 0, 1 }, 1));

        // Expected: 2
        System.out.println(findTargetSumWays(
                new int[] { 1, 2, 1 }, -2));

        // Expected: 8
        System.out.println(findTargetSumWays(
                new int[] { 0, 0, 0 }, 0));
    }
}