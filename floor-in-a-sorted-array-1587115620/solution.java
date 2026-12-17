class Solution {
    public int findFloor(int[] arr, int x) {
        // code here

        int i=0;
        while(i<arr.length&&arr[i]<=x){
            i++;
            }
        
        return i-1;
    }
}
