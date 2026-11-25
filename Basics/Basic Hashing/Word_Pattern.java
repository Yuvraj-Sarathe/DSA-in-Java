//TODO: Check if a string follows a given pattern under a bijection (letter <-> word) - LeetCode 290
// Time: O(n) - split words + one mapping pass
// Space: O(p + w) - two HashMaps for the bijection
// SOLVE: boolean wordPattern(String pattern, String s)

/*
! Given a pattern and a string s, find if s follows the same pattern.

! Here follow means a full match, such that there is a bijection between a letter in pattern and a non-empty word in s. 

! Specifically:

! Each letter in pattern maps to exactly one unique word in s.
! Each unique word in s maps to exactly one letter in pattern.
! No two letters map to the same word, and no two words map to the same letter.
*/

//! Split s into words; length mismatch with the pattern is an instant false.
//! The trick: ONE map keyed by Object holds both letters and words, and map.put returns the PREVIOUS value for that key. Putting pattern.charAt(i) and word[i] at the same position i: if their previous values differ (including one being null), the bijection is broken.
//! Both puts returning the same previous value (or both null on first sight) means consistent mapping — continue. O(n) time, O(p + w) space.

import java.util.HashMap;
import java.util.Map;


public class Word_Pattern {
    public boolean wordPattern(String pattern, String s) {
        String[] word = s.split(" ");

        if (pattern.length() != word.length) return false;

        Map<Object, Integer> map = new HashMap<>(); // Object helps keeping both char and string keys without collision
        for (Integer i = 0; i < pattern.length(); i++){ // used Integer because map.put returns Object i.e. Integer instead of primitive int
            if (map.put(pattern.charAt(i), i) != map.put(word[i], i)) return false; // adds both char and string keys and compare directly if their frequency is same and if not, return false
        }
        return true;
    }
}

// TEST: pattern="abba", s="dog cat cat dog" -> true
// TEST: pattern="abba", s="dog cat cat fish" -> false
// TEST: pattern="aaaa", s="dog cat cat dog" -> false
