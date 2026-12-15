class Solution {
    public int[][] rotateMatrix(int k, int[][] mat) {
        // code here
         int n = mat.length;
         int m = mat[0].length;
         int[][]res = new int[n][m];
         k%=m;
         for(int i=0; i<n; i++){
            int j=0;
            for(j = 0; (j+k)<m; j++){
                res[i][j] = mat[i][j+k];
            }
           
            for(int t=0; j<m; j++){
                res[i][j] = mat[i][t++];
            }

        }

            return res;
        


        
    }
}