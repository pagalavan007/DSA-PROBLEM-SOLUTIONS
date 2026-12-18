class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        for(int i=0;i<mat.length;i++){
            int low=0;
            int high=mat[i].length-1;
            int mid=0;
            while(low<=high){
                mid=(low+high)/2;
                if(mat[i][mid]==x){
                    return true;
                }
                else if(mat[i][mid]>x){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
        }
        return false;
        
    }
}
