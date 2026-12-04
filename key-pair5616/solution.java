class Solution {
    boolean twoSum(int arr[], int target) {
        // code here
        int i=0;
        int n=arr.length;
        int j=n-1;
        Arrays.sort(arr);
        while(i!=j){
            if(arr[i]+arr[j]==target){
                return true;
            }
            else if(arr[i]+arr[j]>target){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
}