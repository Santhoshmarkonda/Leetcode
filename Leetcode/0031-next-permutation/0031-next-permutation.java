class Solution {

    public void reverse(int[] arr, int si, int ei) {
        while (si < ei) {
            int temp = arr[si];
            arr[si] = arr[ei];
            arr[ei] = temp;

            si++;
            ei--;
        }
    }

    public void nextPermutation(int[] nums) {
        int idx = -1, n = nums.length;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                idx = i;
                break;
            }
        }

        if (idx == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        for (int j = n - 1; j > idx; j--) {
            if (nums[j] > nums[idx]) {
                int temp = nums[j];
                nums[j] = nums[idx];
                nums[idx] = temp;
                break;
            }
        }

        reverse(nums, idx + 1, n - 1);
    }
}