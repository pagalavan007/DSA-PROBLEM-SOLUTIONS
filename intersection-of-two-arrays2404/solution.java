import java.util.HashSet;
import java.util.ArrayList;

class Solution{

    // Function to find intersection of two arrays
    static ArrayList<Integer> findIntersection(int[] a, int[] b) {

        // Put all elements of a[] in sa
        HashSet<Integer> sa = new HashSet<>();
        for (int num : b) {
            sa.add(num);
        }

        ArrayList<Integer> result = new ArrayList<>();
        HashSet<Integer> rs = new HashSet<>();
        
        for (int num : a) {

            // If the element is in sa
            if (sa.contains(num)&&!rs.contains(num)) {
                result.add(num);         
                rs.add(num);        
            }
        }

        return result;
    }
}