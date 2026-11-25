//TODO: Find the number closest to zero (positive preferred on tie) - LeetCode 2432
// Time: O(n) - single pass
// Space: O(1) - only the closest variable
// SOLVE: int findClosestNumber(int[] nums)

/*
! Given an integer array nums, return the number closest to zero. If two numbers are equally close (like -1 and 1), return the POSITIVE one.
*/

/*
! Example: [-4, -2, 1, 4, 8] → 1; [2, -1, 1] → 1 (tie between -1 and 1 → positive wins); [-3] → -3.
*/

//! Track a closest candidate; a new number wins when its absolute value is strictly smaller.
//! On an exact tie of |values|, Math.max picks the positive one — which also keeps the current winner when the candidate itself is already positive.
//! Single pass, O(n) time, O(1) space.

public class Closest_Number_to_Zero {
    public int findClosestNumber(int[] nums) {
        // Start with first element as closest
        int closest=nums[0];
        
        for(int i=0; i<nums.length; i++){
            // Update if current is closer to zero
            if(Math.abs(closest) > Math.abs(nums[i])){
                closest = nums[i];
            }
            // If equal distance, prefer positive number
            else if (Math.abs(nums[i]) == Math.abs(closest)) {
                closest = Math.max(closest, nums[i]);
            }
        }
        return closest;
    }
}

// TEST: nums=[-4,-2,1,4,8] -> 1
// TEST: nums=[2,-1,1] -> 1
// TEST: nums=[-3] -> -3
