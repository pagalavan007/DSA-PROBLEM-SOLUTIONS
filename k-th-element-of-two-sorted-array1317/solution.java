class Solution {
    public int kthElement(int a[], int b[], int k) {
        // code here
        int n=a.length;
        int m=b.length;
        int x=n+m;
        int[] arr=new int[x];
        int c=0;
        int d=n;
        for(int i:a){
            arr[c]=i;
            c++;
        }
        for(int i:b){
            arr[d]=i;
            d++;
        }
        Arrays.sort(arr);
        int result=arr[k-1];
        return result;
    }
}