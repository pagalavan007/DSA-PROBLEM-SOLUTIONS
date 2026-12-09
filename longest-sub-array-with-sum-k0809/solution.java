class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        HashMap<Integer,Integer> hm=new HashMap<>();
        int maxlen=0;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum==k){
                maxlen=i+1;
            }
            if(!hm.containsKey(sum)){
                 hm.put(sum,i);
            }
            if(hm.containsKey(sum-k)){
                maxlen=Math.max(maxlen,i-hm.get(sum-k));
            }
            
        }
        return maxlen;
    }
}
