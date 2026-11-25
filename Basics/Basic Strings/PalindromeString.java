//TODO: Check if a string is a valid palindrome (letters+digits only, case-insensitive) - LeetCode 125
// Time: O(n) - one clean-up pass + one two-pointer pass
// Space: O(1) - two pointers (cleaned copy is O(n))
// SOLVE: boolean isPalindrome(String s)

/*
! A phrase is a palindrome if, after converting all uppercase letters to lowercase and removing all non-alphanumeric characters, it reads the same forward and backward.
*/

/*
! Given a string s, return true if it is a palindrome, or false otherwise.
*/

/*
! Example: "A man, a plan, a canal: Panama" → true ("amanaplanacanalpanama"). "race a car" → false.
*/

//! Clean the string first: lowercase everything and strip non-alphanumeric characters with a regex.
//! Then run the classic two-pointer check — L from the start, R from the end, comparing characters until they meet.
//! O(n) for the cleanup + O(n) for the scan; O(1) extra pointers (the cleaned copy itself is O(n)).

public class PalindromeString {
    public boolean isPalindrome(String s) {
        String result = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        int L = 0;
        int R = result.length() - 1;
        
        while (L < R) {
            
            if (result.charAt(L) != result.charAt(R)) {
                return false;
            }
            
            L++;
            R--;
        }
        return true;
    }
}

// TEST: s="A man, a plan, a canal: Panama" -> true
// TEST: s="race a car" -> false
// TEST: s="racecar" -> true
