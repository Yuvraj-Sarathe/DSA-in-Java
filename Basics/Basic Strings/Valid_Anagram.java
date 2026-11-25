//TODO: Check if two strings are anagrams using a fixed-size array frequency map - LeetCode 242
// Time: O(n) - two passes over the strings
// Space: O(1) - fixed 256-slot counter array
// SOLVE: boolean isAnagram(String s, String t)

/*
! Given two strings s and t, return true if t is an anagram of s, and false otherwise — both must contain exactly the same characters with the same frequencies.
*/

/*
! Example: "anagram" and "nagaram" are anagrams (true); "rat" and "car" are not (false).
*/

//! Fixed-size counting array: bump letters[256] for every character of s, decrement for every character of t.
//! Early exit if the lengths differ — they can never be anagrams.
//! If any counter goes negative while consuming t, t has a letter s doesn't — return false. O(n) time, O(1) space (256 slots).

public class Valid_Anagram {
    public boolean isAnagram(String s, String t) {
        int[] letters = new int[256];

        if(s.length() != t.length()) return false;

        for(char a : s.toCharArray()) {
            letters[a]++;
        }
        for(char b : t.toCharArray()) {
            if (--letters[b] < 0) return false;
        }
        return true;
    }
}

// TEST: s="anagram", t="nagaram" -> true
// TEST: s="rat", t="car" -> false
