class Solution {
    public int findMin(int[] arr) {
        // code here
        int low=0;
        int high=arr.length-1;
        int mid=0;
        int min=arr[0];
        while(low<=high){
            mid=(low+high)/2;
            
            if(arr[mid]<min){
                min=arr[mid];
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return min;
    }
}
