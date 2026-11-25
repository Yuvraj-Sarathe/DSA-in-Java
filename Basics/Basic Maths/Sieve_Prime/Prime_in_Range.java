//TODO: Count primes in range [L, R] using a sieve up to R
// Time: O(R log log R) - sieve build dominates
// Space: O(R) - boolean sieve array
// SOLVE: int countPrimes(int L, int R)

/*
! Given a range [L, R], count how many primes lie inside it — build one Sieve of Eratosthenes up to R, then count the primes ≥ L.
*/

/*
! Example: [1, 10] → 4 (2, 3, 5, 7); [10, 20] → 4 (11, 13, 17, 19); [20, 30] → 2 (23, 29).
*/

import java.util.Arrays;

public class Prime_in_Range {
    int countPrimes(int L, int R) {
        //! Sieve of Eratosthenes
        if (R < 2) return 0;
        
        boolean[] isPrime = new boolean[R + 1]; // size just bigger than R
        Arrays.fill(isPrime, true); // assume all are prime
        isPrime[0] = isPrime[1] = false; // 0,1 are not prime

        for (int i = 2; i * i <= R; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= R; j += i) { // inner loop starts from i*i skipping a lot of numbers for optimization
                    isPrime[j] = false; // mark all multiples as not prime
                }
            }
        }

        int count = 0;
        for (int i = Math.max(2, L); i <= R; i++) { // iterate to count all primes
            if (isPrime[i]) count++;
        }
        return count;
    }
}

// TEST: L=1, R=10 -> 4
// TEST: L=10, R=20 -> 4
// TEST: L=20, R=30 -> 2
