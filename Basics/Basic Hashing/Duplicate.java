//TODO: Check if an array contains any duplicate value - LeetCode 217
// Time: O(n) - single pass with set lookups
// Space: O(n) - HashSet of seen elements
// SOLVE: boolean containsDuplicate(int[] nums)

/*
! Given an integer array nums, return true if any value appears at least twice in the array, and false if every element is distinct.
*/

/*
! Example: [1, 2, 3, 1] → true (1 appears twice); [1, 2, 3, 4] → false.
*/

//! HashSet of seen values: walk the array, and before adding each number check if it's already there.
//! First repeat found → return true immediately; a clean pass means all distinct → false.
//! One pass, O(n) time, O(n) set space.

import java.util.HashSet;

public class Duplicate {
    public boolean containsDuplicate(int[] nums) {
        // Track seen numbers
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
            // Find duplicate
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
}

// TEST: nums=[1,2,3,1] -> true
// TEST: nums=[1,2,3,4] -> false
// TEST: nums=[1,1,1,3,3,4,3,2,4,2] -> true
