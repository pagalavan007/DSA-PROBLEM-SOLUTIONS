class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int index=-1;
        int count=0;
        int max_count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==1){
                    count++;
                }
                if(max_count<count){
                    max_count=count;
                    index=i;
                }
                
            }
            count=0;
        }
        return index;
    }
};