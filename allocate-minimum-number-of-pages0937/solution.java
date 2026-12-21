import java.util.Arrays;

public class Solution {
    public int findPages(int[] arr, int k) {
        if (k > arr.length) {
            return -1; // Not enough books
        }

        int[] res=new int[arr.length];
        long high = 0;
        for(int i=0;i<arr.length;i++){
            res[i]=arr[i];
            high+=arr[i];
        }
        Arrays.sort(res);
        long low = res[arr.length-1];
        
        int ans=-1;
        
        long mid=0;
        // Linear search for the minimum possible limit
        while(low<=high) {
            mid=(low+high)/2;
            if (canPlace(arr, mid, k)) {
                ans= (int)mid; 
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    // Check if books can be allocated with given limit
    static boolean canPlace(int[] arr, long limit, int k) {
        int student = 1;
        int pageHold = 0;

        for (int pages : arr) {
            if (pageHold + pages <= limit) {
                pageHold += pages;
            } else {
                student++;
                pageHold = pages;
                if (student > k) return false; 
            }
        }
        return true;
    }

    
   
}
