class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int rows=arr.length;
        int col=arr[0].length-1;
        int row=0;
        
        int max=-1;
        while(row<rows&&col>=0){
            if(arr[row][col]==1){
                max=row;
                col--;
            }
            else{
                row++;
            }
        }
        return max;
    }
};