class Solution {
    public int findFloor(int[] arr, int x) {
        // code here
        int low=0;
        int high=arr.length-1;
        int mid=0;
        int index=-1;
        while(low<=high){
            mid=(low+high)/2;
            if(arr[mid]<=x){
                index=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return index;
    }
}
