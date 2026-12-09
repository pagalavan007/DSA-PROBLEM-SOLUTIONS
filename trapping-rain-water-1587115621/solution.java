class Solution {
    public int maxWater(int arr[]) {
        // code here
        int sum=0;
        int i=0;
        int j=arr.length-1;
        int leftmax=arr[i];
        int rightmax=arr[j];
        while(i<j){
            if(leftmax<rightmax){
                i++;
                leftmax=Math.max(leftmax,arr[i]);
                sum+=leftmax-arr[i];
            }
            else{
                j--;
                rightmax=Math.max(rightmax,arr[j]);
                sum+=rightmax-arr[j];
            }
            
        }
        return sum;
    }
}
