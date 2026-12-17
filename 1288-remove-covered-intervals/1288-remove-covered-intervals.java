class Solution {
    public int removeCoveredIntervals(int[][] intervals) {

        int n = intervals.length;

        Arrays.sort(intervals, (a,b)->{
            if(a[0] == b[0]){
                return b[1] - a[1];
            }
            return a[0]-b[0];
        });

        int removed = 0;
        int prev = 0;

        for(int i = 1; i < n;i++){
            int start = intervals[i][0];int end = intervals[i][1];
            int prevStart = intervals[prev][0]; int prevEnd = intervals[prev][1];

            if(start >= prevStart && end <= prevEnd){
                removed++;
            }else {
                prev = i;
            }
        }

        return n - removed;   
    }
}