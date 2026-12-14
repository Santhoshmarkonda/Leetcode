class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int evenindex = 0;
        int oddindex = 1;
        int[] a = new int[nums.length];

        for(int i:nums){
            if(i%2==0){
                a[evenindex]=i;
                evenindex += 2;
            }else{
                 a[oddindex]=i;
                oddindex += 2;
            }
        }
        return a;
    }
}