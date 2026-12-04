
class ContainerWithMostWater {
    public int maxWater(int[] containers) {
        int i = 0, j = 1, area = 0;
        int n = containers.length;
        for (i = 0; i < n - 1; i++) {
            for (j = i + 1; j < n; j++) {
                area = Math.max(
                        area,
                        Math.min(containers[i], containers[j]) * (j - i));
            }
        }
        return area;

    }

    public int maxWaterv1(int[] containers) {
        int left = 0, right = containers.length - 1;
        int maxHeight = 0;
        while (left < right) {
            maxHeight = Math.max(maxHeight,
                    Math.min(containers[left], containers[right]) * (right - left + 1));
            if (containers[left] < containers[right]) {
                left++;
            }
            else right--;
        }

        return maxHeight;
    }
}
