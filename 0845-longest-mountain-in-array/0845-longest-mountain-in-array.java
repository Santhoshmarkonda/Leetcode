class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length - 1;
        int answer = 0;

        int i = 1;

        while(i < n){
            if(arr[i] > arr[i -1] && arr[i] > arr[i + 1]){
                int left = i;
                int right = i;

                while(left > 0 && arr[left] > arr[left - 1]){
                    left--;
                }

                while(right < n && arr[right] > arr[right + 1]){
                    right++;
                }

                answer = Math.max(answer, right - left + 1);
            }
            i++;
        }
        return answer;
    }
}