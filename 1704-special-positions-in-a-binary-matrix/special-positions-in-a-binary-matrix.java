
class Solution {
    public int numSpecial(int[][] mat) {

        int rows = mat.length;
        int cols = mat[0].length;

        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (mat[i][j] == 1) {

                    int rowCount = 0;
                    int colCount = 0;

                    for (int k = 0; k < cols; k++) {
                        if (mat[i][k] == 1) {
                            rowCount++;
                        }
                    }

                    for (int k = 0; k < rows; k++) {
                        if (mat[k][j] == 1) {
                            colCount++;
                        }
                    }

                    if (rowCount == 1 && colCount == 1) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
