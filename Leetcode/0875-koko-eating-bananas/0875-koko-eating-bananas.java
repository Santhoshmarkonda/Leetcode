class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        for(int num : piles){
            right = Math.max(right, num);
        }

        while(left < right){
            int mid = left + (right - left) / 2;

            int hours = 0;

            for(int n : piles){
                hours += Math.ceil((double)n / mid);
            }

            if(hours <= h){
                right = mid;
            } else{
                left = mid + 1;
            }
            
        }

        return left;
    }
}