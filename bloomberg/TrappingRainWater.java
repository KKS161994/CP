//  is there a possibility that all tower in ascending and descending 
//  What if no towers are given 

public class TrappingRainWater {
    public int trap(int[] height) {
        int maxSoFar = 0, index, area = 0, reqHeight;
        int[] left = new int[height.length];
        for (index = 0; index < height.length; index++) {
            if (height[index] >= height[maxSoFar]) {
                maxSoFar = index;
            }
            left[index] = maxSoFar;

        }

        maxSoFar = height.length - 1;
        for (index = height.length - 2; index > 0; index--) {
            if (height[index] >= height[maxSoFar]) {
                maxSoFar = index;
            }
            reqHeight = Math.min(height[maxSoFar], height[left[index]]);
            if (height[index] < reqHeight)
                area += (reqHeight - height[index]);
        }

        return area;
    }

    public static void main(String[] args) {
        TrappingRainWater sol = new TrappingRainWater();

        System.out.println(sol.trap(
                new int[] { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 })); // 6

        System.out.println(sol.trap(
                new int[] { 4, 2, 0, 3, 2, 5 })); // 9

        System.out.println(sol.trap(
                new int[] { 3, 0, 3 })); // 3

        System.out.println(sol.trap(
                new int[] { 1, 2, 3, 4 })); // 0

        System.out.println(sol.trap(
                new int[] { 4, 3, 2, 1 })); // 0

        System.out.println(sol.trap(
                new int[] { 5 })); // 0

        System.out.println(sol.trap(
                new int[] { 5, 0, 0, 0, 5 })); // 15
    }
}