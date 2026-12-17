class Solution {
    int floorSqrt(int n) {
        // code here
        int low=1;
        int high=n;
        int mid=0;
        int ans=0;
        while(low<=high){
            mid=(low+high)/2;
            if(mid*mid==n){
                return mid;
            }
            else if(mid*mid<n){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
}