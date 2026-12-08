
import java.util.*;

class Solution {
    public int countTriplet(int arr[]) {

        Arrays.sort(arr);

        int n = arr.length;
        int count = 0;

        for (int i = 2; i < n; i++) {

            // Skip duplicate third elements
            if (i > 2 && arr[i] == arr[i - 1]) {
                continue;
            }

            int left = 0;
            int right = i - 1;

            while (left < right) {

                long sum = (long) arr[left] + arr[right];

                if (sum == arr[i]) {

                    count++;

                    int a = arr[left];
                    int b = arr[right];

                    // Skip duplicate first elements
                    while (left < right && arr[left] == a) {
                        left++;
                    }

                    // Skip duplicate second elements
                    while (left < right && arr[right] == b) {
                        right--;
                    }
                }
                else if (sum < arr[i]) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        return count;
    }
}
