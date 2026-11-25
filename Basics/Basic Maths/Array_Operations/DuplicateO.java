//TODO: Check for duplicate elements using an optimal HashSet approach - LeetCode 217
// Time: O(n) - single pass with set add/contains
// Space: O(n) - HashSet of seen elements
// SOLVE: boolean containsDuplicate(int[] nums)

/*
! Given an integer array, check whether any value appears twice — the optimized HashSet version of the duplicate check.
*/

/*
! Example: [1, 2, 3, 1] → true; [1, 2, 3, 4] → false; [1, 1, 1, 3, 3, 4, 3, 2, 4, 2] → true.
*/

import java.util.HashSet;
//! Good optimization
public class DuplicateO {
    public boolean containsDuplicate(int[] nums) {
        // Track seen numbers
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
            // Check if the number 'num' is already in the 'set' HashSet.
            // If it is, return true, otherwise continue to the next iteration.
            if(!set.add(num)){
                return true;
            }
        }
        return false;
    }
}

// TEST: nums=[1,2,3,1] -> true
// TEST: nums=[1,2,3,4] -> false
// TEST: nums=[1,1,1,3,3,4,3,2,4,2] -> true
