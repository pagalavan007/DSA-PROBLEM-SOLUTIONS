class Solution {
    public double medianOf2(int a[], int b[]) {
        // Code Here
        int index=0;
        int m=a.length;
        int n=b.length;
        int[] res=new int[m+n];
        for(int i=0;i<m;i++){
            res[index]=a[i];
            index++;
        }
        for(int j=0;j<n;j++){
            res[index]=b[j];
            index++;
        }
        int low=0;
        int high=index;
        Arrays.sort(res);
        int mid=(low+high)/2;
        if((index)%2==0){
            double ans=(double)(res[mid]+res[mid-1])/2;
            return ans;
        }
        return res[mid];
    }
}