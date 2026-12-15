
class Solution {
    public List<Integer> matrixDiagonally(int[][] mat) {

        List<Integer> result = new ArrayList<>();

        int rows = mat.length;
        int cols = mat[0].length;

        for (int d = 0; d < rows + cols - 1; d++) {

            int start = Math.max(0, d - cols + 1);
            int end = Math.min(rows - 1, d);

            if (d % 2 == 0) {

                for (int i = end; i >= start; i--) {
                    int j = d - i;
                    result.add(mat[i][j]);
                }

            } else {

                for (int i = start; i <= end; i++) {
                    int j = d - i;
                    result.add(mat[i][j]);
                }
            }
        }

        return result;
    }
}
