class Solution {
    public ArrayList<Integer> pattern(int n) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        if(n<=0){
            result.add(n);
            return result;
        }
        recursion(n,result);
        return result;
    }
    public void recursion(int n,ArrayList<Integer> result){
        if(n<=0){
            result.add(n);
            return;
        }
        result.add(n);
        recursion(n-5,result);
        result.add(n);
    }
}