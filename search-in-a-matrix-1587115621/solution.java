class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int row=mat.length;
        int col=mat[0].length;
        int low=0;
        int high=row*col-1;
        int mid=0;
        while(low<=high){
            mid=(low+high)/2;
            int val=mat[mid/col][mid%col];
            if(val==x){
                return true;
            }
            else if(val>x){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return false;
        
    }
}
