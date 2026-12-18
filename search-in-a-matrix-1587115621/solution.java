class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int rows=mat.length;
        int cols=mat[0].length-1;
        int row=0;
        while(row<rows&&cols>=0){
            if(mat[row][cols]==x){
                return true;
            }
            else if(mat[row][cols]<x){
                row++;
            }
            else{
                cols--;
            }
        }
        return false;
        
    }
}
