//TODO: Reverse a 32-bit integer, returning 0 on overflow - LeetCode 7
// Time: O(digits) - one pass building the reversed number
// Space: O(1) - only rev and temp
// SOLVE: int reverse(int x)

/*
! Given a signed 32-bit integer x, return x with its digits reversed. If reversing overflows the 32-bit range, return 0.
*/

/*
! Example: 123 → 321; -123 → -321; 1534237469 → 0 (reversed would exceed Integer.MAX_VALUE).
*/

//! Remember the sign, work with Math.abs(x), peel digits with % 10 building rev = rev * 10 + rem.
//! OVERFLOW GUARD before each multiply: if rev > Integer.MAX_VALUE / 10, or rev == MAX/10 and the next digit > 7, the result can't fit → return 0.
//! Re-apply the sign at the end. O(digits) time, O(1) space. (Slick alternative: do everything in long and check the final value against the int range.)

class Number_Reversed {
    public int reverse(int x) {
        int rev = 0;
        // Remember sign
        boolean isNegative = x < 0;
        x = Math.abs(x);
        
        while(x > 0) {
            //Extract last digit
            int rem = x % 10;
            // Check for overflow before multiplying
            if (rev > Integer.MAX_VALUE / 10 || 
                (rev == Integer.MAX_VALUE / 10 && rem > 7)) {
                return 0;
            }
            // Build reversed number
            rev = rev * 10 + rem;
            x = x / 10;
        }
        
        // Apply original sign
        if (isNegative) {
            rev = -rev;
            // Check for negative overflow
            if (rev < Integer.MIN_VALUE) {
                return 0;
            }
        }
        
        return rev;
    }
}

// TEST: x=123 -> 321
// TEST: x=-123 -> -321
// TEST: x=1534237469 -> 0
