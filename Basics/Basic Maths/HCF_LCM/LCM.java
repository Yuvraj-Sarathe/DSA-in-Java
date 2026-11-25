//TODO: Find LCM of two numbers by brute-force stepping from max(a,b) to a*b
// Time: O(min(a,b)) worst case - one check per multiple of max
// Space: O(1) - only loop variables
// SOLVE: int findLcm(int a, int b)

/*
! Find the LCM (least common multiple) of two numbers by brute force: step through multiples of the larger number until one is divisible by the smaller.
*/

/*
! Example: LCM(4, 6) → 12; LCM(3, 5) → 15; LCM(12, 18) → 36.
*/

//! Only multiples of max(a, b) can be the LCM, so step i by max each time — checking i % min == 0.
//! Loop is bounded by a*b, where the LCM definitely exists (the product is always a common multiple).
//! O(min(a, b)) checks worst case; LCM2.java replaces this with the one-line formula (a·b)/HCF.

public class LCM {
    // Brute force approach
    public int findLcm(int a, int b) {
        int max = Math.max(a, b);
        int min = Math.min(a, b);
        // Start from max, increment by max each time
        for (int i = max; i <= a*b; i+=max) {
            // First number divisible by both is LCM
            if (i % min == 0) {
                return i;
            }
        }
        return a*b;
    }
}

// TEST: a=4, b=6 -> 12
// TEST: a=3, b=5 -> 15
// TEST: a=12, b=18 -> 36
