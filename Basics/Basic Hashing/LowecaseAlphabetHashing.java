//TODO: Precompute frequency of each lowercase letter in a string, then answer q character-count queries
// Time: O(n + q) - one precompute pass + O(1) per query
// Space: O(26) - fixed alphabet array

/*
! Given a string of lowercase letters, precompute how many times each character occurs so every "count of character c" query is O(1).
*/

/*
! The lowercase-letters-only version of the hashing warm-up: the count lives in a fixed array indexed by the character's ASCII code, so 'a' maps to slot 97 and 'z' to 122.
*/

//! precompute(s) bumps hash[s.charAt(i)]++ once per character — direct ASCII indexing, no 26-offset arithmetic needed.
//! getCharacterCount(c) reads the slot in O(1).
//! O(n) precompute + O(1) per query; fixed-size array (declared 256 to keep indexing trivial).

public class LowecaseAlphabetHashing {
    private int[] hash = new int[256];

    public void precompute(String s) {
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)]++;
        }
    }

    public int getCharacterCount(char c) {
        return hash[c];
    }

}