class Solution {
    public void printTillN(int n) {
        // code here
        recursion(1,n);
        
    }
    static void recursion(int x,int i){
        
       
        if(x<=i){
            System.out.print(x+" ");
            recursion(x+1,i);
        }
       
        
    }
}