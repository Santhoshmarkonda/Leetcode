class Solution {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int count = 0;
        for (int i = 0; i < arr.length - 2; i++) {
            int num1 = arr[i];
            for (int j = i + 1; j < arr.length - 1; j++) {
                int num2 = arr[j];
                if (Math.abs(num2 - num1) > a)
                    continue;
                for (int k = j + 1; k < arr.length; k++) {
                    int num3 = arr[k];
                    if (Math.abs(num1 - num3) > c)
                        continue;
                    if (Math.abs(num2 - num3) > b)
                        continue;
                    count++;
                }
            }
        }
        return count;
    }
}