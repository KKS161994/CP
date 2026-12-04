
import java.util.*;

public class LargestRectangleHistogram {

    public int largestRectangleArea(int[] heights) {
        int leftHeight[] = new int[heights.length];
        int rightHeight[] = new int[heights.length];
        int length = heights.length;
        int maxSoFar = 0, i = 0;
        leftHeight[0] = -1;
        for (i = 1; i < length; i++) {
            int temp = i - 1;

            while (temp >= 0 && heights[temp] >= heights[i]) {
                temp = leftHeight[temp];
            }
            leftHeight[i] = temp;
        }
        rightHeight[length - 1] = length;
        for (i = length - 2; i >= 0; i--) {
            int temp = i + 1;

            while (temp <= heights.length - 1 && heights[temp] >= heights[i]) {
                temp = rightHeight[temp];
            }
            rightHeight[i] = temp;
        }

        int leftIndex, rightIndex, maxArea = Integer.MIN_VALUE;
        for (i = 0; i < heights.length; i++) {
            leftIndex = leftHeight[i] + 1;
            rightIndex = rightHeight[i] - 1;
            maxArea = Math.max(maxArea, (rightIndex - leftIndex + 1) * heights[i]);
        }
        // Your implementation
        return maxArea;
    }

    public static void main(String[] args) {
        LargestRectangleHistogram sol = new LargestRectangleHistogram();

        System.out.println(sol.largestRectangleArea(
                new int[] { 2, 1, 5, 6, 2, 3 })); // 10

        System.out.println(sol.largestRectangleArea(
        new int[] { 2, 4 })); // 4

        System.out.println(sol.largestRectangleArea(
        new int[] { 2, 2, 2 })); // 6

        System.out.println(sol.largestRectangleArea(
        new int[] { 1 })); // 1

        System.out.println(sol.largestRectangleArea(
        new int[] { 0, 0, 0 })); // 0

        System.out.println(sol.largestRectangleArea(
        new int[] { 6, 5, 4, 3, 2, 1 })); // 12

        System.out.println(sol.largestRectangleArea(
        new int[] { 1, 2, 3, 4, 5, 6 })); // 12
    }
}
