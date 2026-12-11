class Solution {
    public ArrayList<Integer> sieve(int n) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        if(n>1){
        result.add(2);
            
        }
        for(int i=3;i<=n;i++){
            if(factor(i)){
                result.add(i);
            }
        }
        return result;
    }
    static boolean factor(int i){
        for(int x=2;x*x<=i;x++){
            if(i%x==0){
                return false;
            }
        }
        return true;
        
    }
}