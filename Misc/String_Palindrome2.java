//TODO: Check if a string can become a palindrome after deleting at most one character - LeetCode 680
// Time: O(n) - one two-pointer pass + at most two helper passes
// Space: O(1) - two pointers
// SOLVE: boolean validPalindrome(String s)

/*
! A string is a valid palindrome after deleting AT MOST ONE character. Given s, return true if s can become a palindrome by deleting exactly one character (or zero, if it already is one).
*/

/*
! Example: "aba" → true (already one); "abca" → true (delete 'b' or 'c'); "abc" → false.
*/

//! Two pointers from both ends; while chars match, keep moving inward.
//! On the FIRST mismatch you get one deletion budget: try skipping the left char (check range L+1..R) OR the right char (range L..R-1) — if either range is a palindrome, true.
//! Everything after the first mismatch must already match — that's why one helper check suffices. O(n) time, O(1) space.

public class String_Palindrome2 {
    public boolean validPalindrome(String s) {
        int L = 0;
        int R = s.length() - 1;
        while (L < R) {
            if (s.charAt(L) == s.charAt(R)) {
                L++;
                R--;
            }
            else {
                return isPalindromeRange(s, L + 1, R) || isPalindromeRange(s, L, R - 1);
            }
        }
        return true;
    }
    private boolean isPalindromeRange(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}

// TEST: s="aba" -> true
// TEST: s="abca" -> true
// TEST: s="abc" -> false
