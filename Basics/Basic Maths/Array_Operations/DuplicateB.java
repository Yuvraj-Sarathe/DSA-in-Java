//TODO: Check for duplicate elements using the brute-force SORT approach (baseline, slow)
// Time: O(n log n) - sorting dominates
// Space: O(1) - in-place sort (O(log n) sort stack)
// SOLVE: boolean containsDuplicate(int[] nums)

/*
! Given an integer array, check whether any value appears twice — using the brute-force SORT baseline: sort the array, then duplicates must sit next to each other.
*/

/*
! Example: [1, 2, 3, 1] → true; [1, 2, 3, 4] → false.
*/

import java.util.Arrays;
//! BAD BECAUSE SLOW AS HELL
public class DuplicateB {
    public boolean containsDuplicate(int[] nums) {
        // Sort first (O(n log n) - slow!)
        Arrays.sort(nums);
        // Check adjacent elements for duplicates
        for(int i=1; i< nums.length; i++){
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }
}

// TEST: nums=[1,2,3,1] -> true
// TEST: nums=[1,2,3,4] -> false
