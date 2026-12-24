class Solution {
    void selectionSort(int[] arr) {
        // code here
        int n=arr.length;
        
        int minindex=0;
        for(int i=0;i<=n-2;i++){
            int min=i;
            for(int j=i;j<=n-1;j++){
                if(arr[min]>arr[j]){
                    min=j;
                }
               
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
            
        }
    }
}