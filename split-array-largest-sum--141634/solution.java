import java.util.Arrays;
class Solution {
    public int splitArray(int[] arr, int k) {
        // code here
        int low=Arrays.stream(arr).max().getAsInt();
        int high=Arrays.stream(arr).sum();
        int mid=0;
        int ans=-1;
        if(k==1){
            return high;
        }
        while(low<=high){
            mid=(low+high)/2;
            if(place(arr,mid,k)==true){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    static boolean place(int[] arr, int limit,int k){
        int split=1;
        int valuehold=0;
        for(int j=0;j<arr.length;j++){
            if(valuehold+arr[j]<=limit){
                valuehold+=arr[j];
                
            }
            else{
                split++;
                valuehold=arr[j];
            }
        }
        if(split<=k){
            return true;
        }
        return false;
    }
};