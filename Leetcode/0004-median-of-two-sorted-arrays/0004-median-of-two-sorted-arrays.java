class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        int k = nums1.length + nums2.length;
        double[] merged = new double[k];
        int idx = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                merged[idx] = nums1[i++];
            } else {
                merged[idx] = nums2[j++];
            }
            idx++;
        }

        while (i < nums1.length) {
            merged[idx++] = nums1[i++];
        }

        while (j < nums2.length) {
            merged[idx++] = nums2[j++];
        }

        int mid = 0 + (k - 1) / 2;

        if (k % 2 != 0) {
            return merged[mid];
        } else {
            return (merged[mid] + merged[mid + 1]) / 2;
        }

    }
}