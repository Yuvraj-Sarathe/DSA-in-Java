//TODO: Reverse a character array in place - LeetCode 344
// Time: O(n) - each pair swapped once
// Space: O(1) - in-place two-pointer swap
// SOLVE: void reverseString(char[] s)

/*
! Write a function that reverses a character array in place. The input array s is modified directly and nothing is returned.
*/

/*
! Example: ['h','e','l','l','o'] becomes ['o','l','l','e','h'] (reads "olleh").
*/

//! Two pointers: left at index 0, right at the last index.
//! Swap s[left] and s[right], then move both inward until left >= right.
//! Exactly one swap per pair — O(n) time, O(1) space, fully in place.

public class Reverse_String {
    public void reverseString(char[] s) {
        int left = 0, right = s.length-1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right]; 
            s[right] = temp;
            left++;
            right--;
        }
    }
}

// TEST: s=["h","e","l","l","o"] -> olleh
// TEST: s=["H","a","n","n","a","h"] -> hannaH
