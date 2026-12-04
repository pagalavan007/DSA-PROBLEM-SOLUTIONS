
class Solution {
    public boolean hasTripletSum(int arr[], int target) {
        // code Here
        Arrays.sort(arr);
        int n=arr.length;
        for(int i=0;i<n;i++){
            int low=i+1;
            int high=n-1;
            while(low<high){
                if(arr[low]+arr[high]+arr[i]==target){
                    return true;
                }
                else if(arr[low]+arr[high]+arr[i]>target){
                    high--;
                    
                }
                else{
                    low++;
                }
            }
            
        }
        return false;
    }
}
