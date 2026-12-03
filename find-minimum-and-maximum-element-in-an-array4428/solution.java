class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here\
        ArrayList<Integer> result=new ArrayList<>();
        Arrays.sort(arr);
        int min=arr[0];
        int n=arr.length-1;
        int max=arr[n];
        result.add(min);
        result.add(max);
        return result;
    }
}