class Solution {
    public int findKRotation(int arr[]) {
        // Code here
        int[] re=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            re[i]=arr[i];
        }
        Arrays.sort(re);
        int min=re[0];
        
        int high=arr.length-1;
        for(int i=0;i<=high;i++){
            if(arr[i]==min){
                return i;
            }
        }
        return 0;
    }
}