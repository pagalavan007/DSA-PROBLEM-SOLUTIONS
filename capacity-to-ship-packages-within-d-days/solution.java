import java.util.Arrays;
class Solution {
    public int leastWeightCapacity(ArrayList<Integer> arr, int d) {
        // code here
        int low=Collections.max(arr);
        int high=0;
        for(int i:arr){
            high+=i;
        }
        int mid=0;
        int ans=-1;
        while(low<=high){
            mid=(low+high)/2;
            if(boat(arr,mid,d)==true){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
        
    }
    public static boolean boat(ArrayList<Integer> arr,int limit,int d){
        int count=1;
        int hold=0;
        for(int j:arr){
            if(j+hold<=limit){
                hold+=j;
            }
            else{
                count++;
                hold=j;
            }
        }
        if(count<=d){
            return true;
        }
        return false;
    }
}