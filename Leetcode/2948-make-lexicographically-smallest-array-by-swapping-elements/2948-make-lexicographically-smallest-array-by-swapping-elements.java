import java.util.*;

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> Integer.compare(nums[a], nums[b]));

        int start = 0;

        while (start < n) {
            int end = start;

            while (end + 1 < n &&
                   (long) nums[indices[end + 1]] - nums[indices[end]] <= limit) {
                end++;
            }

            int size = end - start + 1;

            int[] positions = new int[size];
            int[] values = new int[size];

            for (int i = 0; i < size; i++) {
                positions[i] = indices[start + i];
                values[i] = nums[indices[start + i]];
            }

            Arrays.sort(positions);

            for (int i = 0; i < size; i++) {
                nums[positions[i]] = values[i];
            }

            start = end + 1;
        }

        return nums;
    }
}