//TODO: Check if goal can be obtained by rotating string s any number of times - LeetCode 796
// Time: O(n) - contains() scans s+s (length 2n)
// Space: O(n) - concatenated string s+s
// SOLVE: boolean rotateString(String s, String goal)

/*
! Given two strings s and goal, return true if and only if s can become goal after some number of shifts — a shift moves the leftmost character of s to the rightmost position.
*/

/*
! Example: s = "abcde", goal = "cdeab" → true (two shifts). s = "abcde", goal = "abced" → false.
*/

//! Every rotation of s is a substring of s + s — concatenating s with itself lists all rotations in one string.
//! So the whole check is (s + s).contains(goal), after confirming the lengths match (different lengths can never rotate into each other).
//! O(n) time for the contains scan over length 2n, O(n) extra for the concatenation.

public class RotateString {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;

        String concat = s+s;

        return concat.contains(goal);
    }
}

// TEST: s="abcde", goal="cdeab" -> true
// TEST: s="abcde", goal="abced" -> false
