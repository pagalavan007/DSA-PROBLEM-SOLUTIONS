class Solution {
    public int aggressiveCows(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int max=1;
        int high=arr[arr.length-1]-arr[0];
        int low=0;
        int mid=0;
        while(low<=high){
            mid=(low+high)/2;
            if(canplace(arr,k,mid)==true){
                max=mid;
                low=mid+1;
                continue;
            }
            else{
                high=mid-1;
            }
           
        }
        
        return max;
        
    }
    public static boolean canplace(int[] arr,int k,int i){
        int countcow=1;
        int lastplaced=arr[0];
        for(int j=1;j<arr.length;j++){
            if(arr[j]-lastplaced>=i){
                countcow++;
                lastplaced=arr[j];
            }
        }
        if(countcow>=k){
            return true;
        }
        return false;
    }
}