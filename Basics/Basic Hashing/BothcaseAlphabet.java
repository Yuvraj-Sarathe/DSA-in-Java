//TODO: Precompute frequency of every character (both cases) in a string, then answer q character-count queries
// Time: O(n + q) - one precompute pass + O(1) per query
// Space: O(256) - fixed ASCII hash array

/*
! Given a string s, precompute the frequency of every character (uppercase, lowercase, anything ASCII) so that each "how many times does character c appear?" query is answered instantly.
*/

/*
! This is the hashing warm-up: one O(n) counting pass over a fixed 256-slot array, then O(1) per query for any number of queries.
*/

//! Hash array of size 256 indexes every possible char value directly — hash[s.charAt(i)]++ during the constructor.
//! query(c) is just a lookup: return hash[c]. No map, no searching.
//! O(n) precompute + O(1) per query; O(256) space regardless of input length.

public class BothcaseAlphabet {
    private final int[] hash = new int[256];

    public BothcaseAlphabet(String s) {
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)]++;
        }
    }
    
    public int query(char c) {
        return hash[c];
    }
}
