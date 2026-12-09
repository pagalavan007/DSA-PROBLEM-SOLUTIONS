import java.util.*;
class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // code here
        ArrayList<Integer> result= new ArrayList<>();
        HashSet<Integer> seen=new HashSet<>();
        int n=a.length;
        int m=b.length;
        for(int i=0;i<n;i++){
            if(!seen.contains(a[i])){
                result.add(a[i]);
                seen.add(a[i]);
            }
        }
        for(int i=0;i<m;i++){
            if(!seen.contains(b[i])){
                result.add(b[i]);
                seen.add(b[i]);
            }
        }
        return result;
    }
    
}