class Solution {
    public int peakElement(int[] arr) {
        // code here
        int index=0;
        int low=0;
        int high=arr.length-1;
        int mid=0;
        
        while(low<=high){
            mid=(low+high)/2;
            if(mid==arr.length-1||arr[mid+1]<arr[mid]){
               
                index=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return index;
    }
}