//TODO: Check if n is a power of three - LeetCode 342
// Time: O(log_3 n) - keep dividing by 3
// Space: O(1) - only the input variable
// SOLVE: boolean isPowerOfThree(int n)

/*
! Given an integer n, return true if it is a power of three (n = 3^k for some k ≥ 0), false otherwise.
*/

/*
! Example: 27 → true (3³); 0 → false; 9 → true (3²); n ≤ 0 → false.
*/

//! Same divide-out pattern as Power2 but with base 3: reject non-positive, divide while n % 3 == 0.
//! n == 1 at the end → pure power of three.
//! O(log₃ n) time, O(1) space. (No single-bit trick exists for 3 — another option is looping over powers, or the 3^19 divides-max-int check.)

public class Power3 {
    public boolean isPowerOfThree(int n) {
        if(n <= 0) return false;
        while(n % 3 == 0){
            n /= 3;
        }
        return n == 1;
    }
}

// TEST: n=27 -> true
// TEST: n=0 -> false
// TEST: n=9 -> true
