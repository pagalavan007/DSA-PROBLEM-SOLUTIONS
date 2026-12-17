class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        int low=0;
        int high=arr.length-1;
        while(low<=high&&arr[low]!=x){
            low++;
        }
        while(high>=low&&arr[high]!=x){
            high--;
        }
        if(low<=high&&arr[low]==x&&arr[high]==x){
            result.add(low);
            result.add(high);
        }
        else{
            result.add(-1);
            result.add(-1);
            
        }

        return result;
        
    }
}
