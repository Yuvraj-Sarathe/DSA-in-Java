//TODO: Check if a non-negative integer reads the same forwards and backwards - LeetCode 9
// Time: O(digits) - reverse-and-compare loop
// Space: O(1) - only rev and temp
// SOLVE: boolean isPalindrome(int x)

/*
! Given an integer x, return true if x reads the same forwards and backwards (a palindrome number). Negative numbers are never palindromes because of the minus sign.
*/

/*
! Example: 121 → true; -121 → false (121- backwards); 10 → false (01).
*/

//! Instant false for x < 0.
//! Reverse x into rev with the % 10 / * 10 peel, keeping the original in temp.
//! temp == rev decides it. O(digits) time, O(1) space. (Optimal variant: reverse only HALF the number and compare halves — avoids any overflow question entirely.)

public class Palindrome {
    public boolean isPalindrome(int x) {
        // Negative numbers can't be palindromes
        if(x < 0) {
            return false;
        }
        // Store original number
        int rev = 0, temp = x;
        // Reverse the number
        while(x != 0) {
            int rem = x % 10;
            rev = rev * 10 + rem;
            x /= 10;
        }
        // Compare original with reversed
        return temp == rev;
    }
}

// TEST: x=121 -> true
// TEST: x=-121 -> false
// TEST: x=10 -> false
