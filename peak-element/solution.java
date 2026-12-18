class Solution {
    public int peakElement(int[] arr) {
        // code here
        int[] re=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            re[i]=arr[i];
        }
        Arrays.sort(re);
        int max=re[re.length-1];
        for(int i=0;i<arr.length;i++){
            if(arr[i]==max){
                return i;
            }
        }
        return 0;
    }
}