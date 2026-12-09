class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        int n=arr.length;
        HashSet<Integer> seen=new HashSet<>();
        for(int a:arr){
            if(!seen.contains(a)){
                result.add(a);
                seen.add(a);
            }
        }
        return result;
    }
}
