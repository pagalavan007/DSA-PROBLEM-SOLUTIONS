class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int max=arr[0];
        int n=arr.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            max=Math.max(max,sum);
            if(sum<0){
                sum=0;
            }
            
        }
        return max; 
    }
}
