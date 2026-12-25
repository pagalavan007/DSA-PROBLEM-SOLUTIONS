class Solution {
    public void mergeSort(int arr[], int l, int r) {
        // code here
        if(l<r){ 
            int mid=l+(r-l)/2;
            mergeSort(arr,l,mid);
            mergeSort(arr,mid+1,r);
            merge(arr,l,mid,r);
        }
    }
    public static void merge(int[] arr,int l,int mid,int r){
        List<Integer> temp=new ArrayList<>();
        int i=l;
        int j=mid+1;
        while(i<=mid&&j<=r){
            if(arr[i]<=arr[j]){
                temp.add(arr[i]);
                i++;
            }
            else{
                temp.add(arr[j]);
                j++;
            }
        }
        while(i<=mid){
            temp.add(arr[i]);
            i++;
        }
        while(j<=r){
            temp.add(arr[j]);
            j++;
        }
        for(int x=l;x<=r;x++){
            arr[x]=temp.get(x-l);
        }
        
    }
}