class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l = 0, avg = 0, sum  = 0, ans = 0;
        for(int r = 0; r < arr.length; r++){
            sum += arr[r];
            if(r - l + 1 == k){
                if(sum/k >= threshold){
                    ans++;
                }
                sum -= arr[l];
                l++;
            }
        }
        return ans;
    }
}