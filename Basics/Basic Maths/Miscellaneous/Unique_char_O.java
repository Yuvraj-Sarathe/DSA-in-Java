//TODO: Find index of the first non-repeating character using a frequency array - LeetCode 387 (optimized)
// Time: O(n) - count pass + lookup pass
// Space: O(128) - fixed ASCII frequency array
// SOLVE: int firstUniqChar(String str)

/*
! Given a string, return the index of its FIRST non-repeating character, or -1 if none exists — the optimized frequency-array version.
*/

/*
! Example: "leetcode" → 0; "loveleetcode" → 2; "aabb" → -1.
*/

public class Unique_char_O {
    public int firstUniqChar(String str) {
        //! Find index of first non-repeating character in O(n) time
        //! Use frequency array to count occurrences

        int[] occ = new int[128]; // ASCII characters (0-127)
        
        for(int i = 0; i < str.length(); i++){ // Count frequency of each char
            occ[str.charAt(i)]++;
        }
        
        for(int i = 0; i < str.length(); i++){ // Find first char with frequency 1
            if(occ[str.charAt(i)] == 1){
                return i; // Return index
            }
        }
        
        return -1; // No unique character found
    }
}

// TEST: str="leetcode" -> 0
// TEST: str="loveleetcode" -> 2
// TEST: str="aabb" -> -1
