class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> set = new HashSet<>();

        for(int num : candyType){
            set.add(num);
        }
        int n = candyType.length;
        int t = set.size();

        return (n/2 < t)? n/2 : t;
        
    }
}