class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] arr = new int[n];
        for (int right = 0; right < n; right++) {
            if (k > 0) {
                int sum = 0;
                int left = 0;
                int currentIndex = right;
                while (left < k) {
                    int index = (currentIndex + 1) % n;
                    sum += code[index];
                    currentIndex++;
                    left++;
                }
                arr[right] = sum;
            }
            else if (k < 0) {
                int sum = 0;
                int left = 0;
                int currentIndex = right;
                while (left > k) {
                    int index = (currentIndex - 1 + n) % n;
                    sum += code[index];
                    currentIndex--;
                    left--;
                }
                arr[right] = sum;
            } else {
                arr[right] = 0;
            }
        }
        return arr;
    }
}