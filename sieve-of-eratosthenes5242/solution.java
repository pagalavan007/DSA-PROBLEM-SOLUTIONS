public class Solution {
    public ArrayList<Integer> sieve(int n) {
        ArrayList<Integer> result = new ArrayList<>();

        

        // Boolean array to track prime status
        boolean[] isPrime = new boolean[n + 1];

        // Initially assume all numbers >= 2 are prime
        for (int i = 2; i <= n; i++) {
            isPrime[i] = true;
        }

        // Sieve of Eratosthenes
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Collect all primes
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                result.add(i);
            }
        }

        return result;
    }

}
