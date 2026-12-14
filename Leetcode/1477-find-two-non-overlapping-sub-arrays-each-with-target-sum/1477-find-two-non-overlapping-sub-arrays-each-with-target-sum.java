class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length,s=0,l=0,ans=n+1;
        int[] dp=new int[n+1];
        Arrays.fill(dp,n);

        for(int r=0;r<n;r++){
            s+=arr[r];

            while(s>target)
                s-=arr[l++];

            dp[r+1]=dp[r];

            if(s==target){
                int len=r-l+1;
                ans=Math.min(ans,len+dp[l]);
                dp[r+1]=Math.min(dp[r],len);
            }
        }

        return ans==n+1?-1:ans;
    }
}