class Solution {
    public int findKRotation(int arr[]) {
        // Code here
        int low=0;
        int high=arr.length-1;
        int min=arr[0];
        int mid=0;
        int index=0;
        while(low<=high){
            mid=(low+high)/2;
            if(min>arr[mid]){
                min=arr[mid];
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