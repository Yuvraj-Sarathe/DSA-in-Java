//TODO: Find LCM of two numbers optimally using LCM = (a*b)/HCF
// Time: O(log min(a,b)) - Euclidean HCF dominates
// Space: O(log min(a,b)) - HCF recursion depth
// SOLVE: int findLcm(int a, int b)

/*
! Find the LCM of two numbers with the identity LCM(a, b) × HCF(a, b) = a × b — so LCM = (a × b) / HCF, computed via recursive Euclidean HCF.
*/

/*
! Example: LCM(4, 6) → 24 / 2 = 12; LCM(3, 5) → 15; LCM(12, 18) → 216 / 6 = 36.
*/

//! hcf() is the one-liner Euclidean recursion: (b == 0) ? a : hcf(b, a % b).
//! findLcm = (a * b) / hcf(a, b) — divide by the HCF to remove the shared factor counted twice.
//! O(log min(a, b)) total — the optimal pair to the brute-force LCM.java.

public class LCM2 {
    // Optimized: hcf*lcm = a*b
    // Euclidean algorithm for HCF
    int hcf(int a, int b){
        return (b == 0) ? a : hcf(b, a%b);
    }

    // ⚡ Formula: LCM = (a*b)/HCF - much faster!
    public int findLcm(int a, int b){
        return (a*b)/hcf(a,b);
    }
}

// TEST: a=4, b=6 -> 12
// TEST: a=3, b=5 -> 15
// TEST: a=12, b=18 -> 36
