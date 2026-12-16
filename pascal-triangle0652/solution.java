class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer>result= new ArrayList<>();
        result.add(1);
        if(n==1){
            return result;
        }
       
        recursion(n,result,1,1);
        return result;
    }
    public void recursion(int n,ArrayList<Integer> result,int i,int ans){
        if(i<n){
        ans=ans*(n-i);
        ans=ans/i;
        result.add(ans);
        
        recursion(n,result,i+1,ans);
        }
    }
}