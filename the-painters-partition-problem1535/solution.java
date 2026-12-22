class Solution {
    public int minTime(int[] arr, int k) {
        // code here
        int sum=0;
        int[] res=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            res[i]=arr[i];
            sum+=arr[i];
        }
        Arrays.sort(res);
        int low=res[arr.length-1];
        int high=sum;
        if(k==1){
            return sum;
        }
        int ans=-1;
        int mid=0;
        while(low<=high){
            mid=(low+high)/2;
            if(place(arr,mid,k)==true){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    static boolean place(int[] arr,int limit,int k){
        int painter=1;
        int time=0;
        for(int j=0;j<arr.length;j++){
            if(time+arr[j]<=limit){
                time+=arr[j];
            }
            else{
                time=arr[j];
                painter++;
            }
        }
        if(painter<=k){
            return true;
        }
        return false;
    }
}
