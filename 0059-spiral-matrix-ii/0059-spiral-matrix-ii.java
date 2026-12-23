class Solution {
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];

        int startRow = 0, endRow = n - 1, startCol = 0, endCol = n - 1;
        int x = 1;

        while (startRow <= endRow && startCol <= endCol) {
            //top
            for (int j = startCol; j <= endCol; j++) {
                matrix[startRow][j] = x++;
            }

            //right
            for (int i = startRow + 1; i <= endRow; i++) {
                matrix[i][endCol] = x++;
            }

            //bottom
            if (startRow < endRow) {
                for (int j = endCol - 1; j >= startCol; j--) {
                    matrix[endRow][j] = x++;
                }
            }

            //left
            if (startCol < endCol) {
                for (int i = endRow - 1; i > startRow; i--) {
                    matrix[i][startCol] = x++;
                }
            }

            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }
        return matrix;
    }
}