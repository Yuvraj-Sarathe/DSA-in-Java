//TODO: Check if a string is a palindrome using recursion (iterative two-pointer version lives in ../Basic Strings/PalindromeString.java) - LeetCode 125
// Time: O(n) - one recursive call per outer pair
// Space: O(n) - recursion stack
// SOLVE: boolean isPalindrome(String s)

/*
! A phrase is a palindrome if, after converting all uppercase letters to lowercase and removing all non-alphanumeric characters, it reads the same forward and backward. Given a string s, return true if it is a palindrome — solved with recursion instead of a loop.
*/

/*
! Example: "A man, a plan, a canal: Panama" → true; "race a car" → false. (The iterative two-pointer version lives in Basics/Basic Strings/PalindromeString.java.)
*/

public class String_Palindrome {
    public boolean isPalindrome(String s) {
        String result = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        //! Loop/two-pointer Approach -> visit ../Basic Strings/PalindromeString.java for that approach

        //! Recursion Approach
        return checkPalindrome(0, result);
    }
    private boolean checkPalindrome(int i, String res) {
        int n = res.length();

        if (i >= n / 2) return true;
        if (res.charAt(i) != res.charAt(n - i - 1)) return false;
        return checkPalindrome(i + 1, res);
    }
}

// TEST: s="A man, a plan, a canal: Panama" -> true
// TEST: s="race a car" -> false
// TEST: s="racecar" -> true
