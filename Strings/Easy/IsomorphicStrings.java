//TODO: Check if two strings are isomorphic (character mapping is bijective) - LeetCode 205
// Time: O(n) - one pass building the mapping
// Space: O(k) - map + set over distinct characters
// SOLVE: boolean isIsomorphic(String s, String t)

/*
! Two strings s and t are isomorphic if the characters in s can be replaced to get t, with a consistent one-to-one mapping: every occurrence of a character maps to the same character, and no two different characters map to the same character (a bijection).
*/

/*
! Example: "egg" and "add" are isomorphic (e→a, g→d). "foo" and "bar" are not (o would have to map to both a and r). "paper" and "title" are isomorphic.
*/

//! One HashMap mapST holds the s→t mapping; a HashSet setT records characters of t already claimed.
//! On each position: if s[i] is mapped, it must equal t[i]; if it's new, t[i] must be unclaimed — otherwise two s-characters would collide on one t-character.
//! Both checks together enforce the bijection in a single O(n) pass.

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();
        
        Map<Character, Character> mapST = new HashMap<>();
        Set<Character> setT = new HashSet<>();
        
        for (int i = 0; i < sChar.length; i++) {
            char original = sChar[i];
            char replacement = tChar[i];
            
            if (mapST.containsKey(original)) {
                if (mapST.get(original) != replacement) {
                    return false;
                }
            } else {
                if (setT.contains(replacement)) {
                    return false;
                }
                mapST.put(original, replacement);
                setT.add(replacement);
            }
        }
        return true;
    }
}

// TEST: s="egg", t="add" -> true
// TEST: s="foo", t="bar" -> false
// TEST: s="paper", t="title" -> true
