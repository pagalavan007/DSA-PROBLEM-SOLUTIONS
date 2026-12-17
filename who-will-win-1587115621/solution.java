class Solution {
    public int binarySearch(int[] arr, int k) {
        // code here
        int index=-1;
        int low=0;
        int high=arr.length-1;
        int mid=(low+high)/2;
        while(low<=high){
            
            if(arr[mid]==k){
                index=mid;
                break;
            }
            else if(arr[mid]<k){
                low=mid+1;
                
                
            }
            else{
                high=mid-1;
            }
            mid=(low+high)/2;
        }
        return index;
    }
}