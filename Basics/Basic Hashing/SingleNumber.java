//TODO: Find the number that appears exactly once when every other number appears twice - LeetCode 136 (HashMap approach)
// Time: O(n) - two passes (count then lookup)
// Space: O(n) - HashMap of frequencies
// SOLVE: int singleNumber(int[] nums)

/*
! Given a non-empty array where every element appears twice except one, find that single one. HashMap-counting version (LeetCode 136).
*/

/*
! Example: [2, 2, 1] → 1; [4, 1, 2, 1, 2] → 4; [1] → 1.
*/

//! First pass: count every number into a HashMap.
//! Second pass: the first number whose count is 1 is the answer — returning the first keeps input order.
//! O(n) time, O(n) space. The classic O(1)-space answer is XOR-ing everything (pairs cancel, the single number survives) — worth doing next.

import java.util.HashMap;
import java.util.Map;
// Find the number that is not repeated in an array
public class SingleNumber {
    public int singleNumber(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
    
        for (int x : nums) {
            counts.put(x, counts.getOrDefault(x, 0) + 1); // puts the number in the map and updates its frequency
        }
        
        for (int x : nums) {
            if (counts.get(x) == 1) { // if freq==1 then it is unique
                return x;
            }
        }
        return -1;
    }
}

// TEST: nums=[2,2,1] -> 1
// TEST: nums=[4,1,2,1,2] -> 4
// TEST: nums=[1] -> 1
