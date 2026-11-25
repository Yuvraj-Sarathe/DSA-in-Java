//TODO: Find index of the first non-repeating character using indexOf/lastIndexOf - LeetCode 387 (naive)
// Time: O(n^2) - indexOf/lastIndexOf scan per character
// Space: O(1) - no extra structures
// SOLVE: int firstUniqChar(String str)

/*
! Given a string, return the index of its FIRST non-repeating character, or -1 if none exists. This is the naive indexOf/lastIndexOf version.
*/

/*
! Example: "leetcode" → 0 ('l' occurs once); "loveleetcode" → 2 ('v' is the first unique); "aabb" → -1.
*/

//! For each position i, char c is unique iff str.indexOf(c) == str.lastIndexOf(c) — its first and last occurrence coincide.
//! Return the first such i.
//! O(n²) worst case (two full scans per character) — Unique_char_O.java in the same folder does it in O(n) with a frequency array.

public class Unique_char {
    public int firstUniqChar(String str) {
        //* str.indexOf(character) gives the first index of character
        //* str.lastIndexOf(character) gives the last index of character
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                return i;
            }
        }
        return -1;
    }
}

// TEST: str="leetcode" -> 0
// TEST: str="loveleetcode" -> 2
// TEST: str="aabb" -> -1
