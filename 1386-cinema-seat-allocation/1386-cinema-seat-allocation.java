class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, boolean[]> map = new HashMap<>();

        for (int[] seat : reservedSeats) {
            int row = seat[0];
            int seatNumber = seat[1];

            map.putIfAbsent(row, new boolean[11]);
            map.get(row)[seatNumber] = true;
        }

        int ans = 0;

        ans = 2 * (n - map.size());

        for (int row : map.keySet()) {
            boolean[] reserved = map.get(row);

            boolean left = !reserved[2] && !reserved[3]
            && !reserved[4] && !reserved[5];

            boolean middle = !reserved[4] && !reserved[5]
            && !reserved[6] && !reserved[7];

            boolean right = !reserved[6] && !reserved[7]
            && !reserved[8] && !reserved[9];

            if(left && right){
                ans += 2;
            } else if(left || middle || right){
                ans += 1;
            }
        }

        return ans;
    }
}