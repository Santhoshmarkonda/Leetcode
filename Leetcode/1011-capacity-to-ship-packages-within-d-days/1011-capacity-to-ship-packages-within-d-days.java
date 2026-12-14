class Solution {

    public static boolean possible(int[] weights, int capacity, int days) {

    int currentLoad = 0;
    int requiredDays = 1;

    for (int weight : weights) {

        if (currentLoad + weight <= capacity) {
            currentLoad += weight;
        } else {
            requiredDays++;
            currentLoad = weight;
        }
    }

    return requiredDays <= days;
    }

    public int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;

        for(int num : weights){
            left = Math.max(num, left);
            right += num;
        }

        while(left < right){
            int mid = left + (right - left)/2;
            if(possible(weights, mid, days)){
                right = mid;
            } else{
                left = mid + 1;
            }
        }

        return left;
    }
}