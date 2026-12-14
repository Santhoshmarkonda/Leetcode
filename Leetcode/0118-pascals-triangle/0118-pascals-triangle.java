class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> list = new ArrayList<>();

        for (int row = 1; row <= numRows; row++) {
            List<Integer> newList = new ArrayList<>();
            newList.add(1);

            if (row == 1) {
                list.add(newList);
                continue;
            }

            List<Integer> previous = list.get(row - 2);

            for (int j = 1; j < row - 1; j++) {
                int value = previous.get(j - 1) + previous.get(j);
                newList.add(value);
            }
 
            newList.add(1);
            list.add(newList);
        }

        return list;
    }
}