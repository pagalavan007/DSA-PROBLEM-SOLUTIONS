class Solution {
    public int reverseExponentiation(int n) {
        // code here
        int rev=reverse(n);
        return power(n,rev);
    }
    static int reverse(int n){
        int rev=0;
        int n1=n;
        while(n>0){
            
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        return rev;
    }
    static int power(int x,int y){
        int res=1;
        while(y>0){
        if(y%2==1){
            res*=x;
        }
        x=x*x;
        y=y/2;
        }
        return res;
    }
}
