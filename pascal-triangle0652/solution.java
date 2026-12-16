class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer>result= new ArrayList<>();
        result.add(1);
        if(n==1){
            return result;
        }
       
        recursion(n,result);
        return result;
    }
    public void recursion(int n,ArrayList<Integer> result){
        int ans=1;
        for(int i=1;i<n;i++){
            ans=ans*(n-i);
            ans=ans/i;
            result.add(ans);
        }
    }
}