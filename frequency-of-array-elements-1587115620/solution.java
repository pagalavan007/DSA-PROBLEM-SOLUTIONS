class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        // code here
        HashMap<Integer,Integer> hmap=new HashMap<>();
        for(int i=1;i<=arr.length;i++){
            hmap.put(i,0);
        }
        for(int i=0;i<arr.length;i++){
            if(hmap.containsKey(arr[i])){
                hmap.put(arr[i],hmap.get(arr[i])+1);
            }
            
            
        }
        ArrayList<Integer> result = new ArrayList<>(hmap.values());
        return result;
    }
}
