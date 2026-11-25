//TODO: Check if a number is happy with O(1) space by detecting the known 4-cycle - LeetCode 202
// Time: O(log n) amortized - digit-square iterations
// Space: O(1) - no visited set
// SOLVE: boolean isHappy(int n)

/*
! A happy number eventually reaches 1 under the replace-with-sum-of-squared-digits operation. Given n, return true if it is happy — O(1)-space version that exploits the known cycle.
*/

/*
! Example: 19 → true; 1 → true; 2 → false.
*/

//! Key fact: EVERY unhappy number's cycle contains 4 — so looping until n is 1 or 4 decides happiness without any visited set.
//! Each iteration replaces n with the digit-square sum (the same % 10 / * / 10 peeling).
//! n == 1 → true, n == 4 → false. Same time complexity as the set version, zero extra space.

public class HappyNumberOptimized {
    public boolean isHappy(int n) {
        // Keep looping until we reach 1 (happy) or 4 (cycle detected - unhappy)
        // All unhappy numbers eventually enter a cycle that includes 4
        while(n != 1 && n != 4){
            int sum = 0;

            while(n > 0){
                int d = n % 10;
                sum += d * d;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }
}

// TEST: n=19 -> true
// TEST: n=1 -> true
// TEST: n=2 -> false
