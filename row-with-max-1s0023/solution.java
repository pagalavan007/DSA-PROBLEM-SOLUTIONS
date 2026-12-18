class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int count=0;
        int max_count=-1;
        int index=-1;
        for(int i=0;i<arr.length;i++){
            int low=0;
            int high=arr[i].length-1;
            int mid=0;
            
            int end=high;
            int start=-1;
            while(low<=high){
                mid=(low+high)/2;
                if(arr[i][mid]==1){
                    start=mid;
                    high=mid-1;
                    
                }
                else{
                    low=mid+1;
                }
                
            }
            if(start!=-1){
                count=end-start+1;
                if(max_count<count){
                    max_count=count;
                    index=i;
                }
            }
            
        }
        return index;
    }
};