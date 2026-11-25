//TODO: Find the longest common prefix string among an array of strings - LeetCode 14
// Time: O(S) - shrink prefix while scanning all strings (S = total characters)
// Space: O(n) - prefix substring copies
// SOLVE: String longestCommonPrefix(String[] strs)

/*
! Write a function to find the longest common prefix string amongst an array of strings. If there is no common prefix, return an empty string "".
*/

/*
! Examples: ["flower","flow","flight"] → "fl"; ["dog","racecar","car"] → "".
*/

//! Assume the whole first string is the prefix, then shrink it string by string.
//! While strs[i].indexOf(prefix) != 0 (prefix is not a prefix of strs[i]), chop the last character; empty prefix → return "".
//! Every character is examined at most once per string — O(S) where S is the total characters.

public class Prefix {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        String prefix = strs[0];

        for(int i = 0; i < strs.length; i++){
            while(strs[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0, prefix.length()-1);
                if(prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}

// TEST: strs=["flower","flow","flight"] -> fl
// TEST: strs=["dog","racecar","car"] -> ""
// TEST: strs=["interspecies","interstellar","interstate"] -> inters
