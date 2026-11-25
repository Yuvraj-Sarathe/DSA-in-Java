//TODO: Check if n is a power of two - LeetCode 231
// Time: O(log n) - keep dividing by 2
// Space: O(1) - only the input variable
// SOLVE: boolean isPowerOfTwo(int n)

/*
! Given an integer n, return true if it is a power of two (n = 2^k for some k ≥ 0), false otherwise.
*/

/*
! Example: 1 → true (2⁰); 16 → true (2⁴); 3 → false; n ≤ 0 → false.
*/

//! Reject non-positive input, then keep dividing by 2 while even.
//! Reaching exactly 1 means every factor was a 2 → true; any odd remainder > 1 means a foreign prime factor → false.
//! O(log₂ n) divisions, O(1) space. (Bit-trick upgrade: n > 0 && (n & (n-1)) == 0 — a power of two has exactly one set bit.)

public class Power2 {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0) return false;
        while(n % 2 == 0){
            n /= 2;
        }
        return n == 1;
    }
}

// TEST: n=1 -> true
// TEST: n=16 -> true
// TEST: n=3 -> false
