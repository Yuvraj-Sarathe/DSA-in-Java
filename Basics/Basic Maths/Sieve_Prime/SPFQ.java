//TODO: Precompute the Smallest Prime Factor (SPF) of every number with a sieve, then factorize any number in O(log n)
// Time: O(MAX log log MAX) precompute + O(log n) per query
// Space: O(MAX) - SPF array

/*
! Precompute the Smallest Prime Factor (SPF) of every number up to MAX using a sieve, then answer "factorize n" queries in O(log n) by repeatedly dividing by spf[n]. Runs a demo main (sieve(1000), factorizes 120 and 37).
*/

/*
! Example: factorization of 120 → [2, 2, 2, 3, 5]; 37 (prime) → [37].
*/

import java.util.*;

public class SPFQ {
    //! SPF = Smallest Prime Factor for each number
    //! Precompute SPF using sieve, then factorize in O(log n)
    
    static int[] spf;

    static void sieve(int MAX) {
        spf = new int[MAX + 1];
        
        for (int i = 2; i <= MAX; i++) spf[i] = i; // Initialize: each number is its own SPF
        
        for (int i = 2; i * i <= MAX; i++) {
            if (spf[i] == i) { // i is prime
                for (int j = i * i; j <= MAX; j += i) { // Mark multiples
                    if (spf[j] == j) spf[j] = i; // Set SPF to smallest prime
                }
            }
        }
    }

    static List<Integer> getFactorization(int n) {
        //! Get prime factorization by repeatedly dividing by SPF
        
        List<Integer> factors = new ArrayList<>();
        
        while (n != 1) {
            factors.add(spf[n]); // Add smallest prime factor
            n /= spf[n]; // Divide by SPF
        }
        
        return factors;
    }

    public static void main(String[] args) {
        //TESTCASES
        sieve(1000);
        System.out.println(getFactorization(120));
        System.out.println(getFactorization(37));
    }
}

// TEST:  -> [2, 2, 2, 3, 5]\n[37]
