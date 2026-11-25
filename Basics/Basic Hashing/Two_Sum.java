//TODO: Return indices of two numbers that add up to a target - LeetCode 1
// Time: O(n) - single pass with complement lookup
// Space: O(n) - HashMap of value -> index
// SOLVE: int[] twoSum(int[] nums, int target)

//! Single pass with a value → index map: for each nums[i], compute complement = target - nums[i] and check the map BEFORE inserting.
//! Hit → return [map.get(complement), i]; miss → put(nums[i], i) and move on.
//! Checking before inserting is what forbids using the same element twice. O(n) time, O(n) space; returns [] when no pair exists (guaranteed not to happen on LeetCode).

import java.util.HashMap;
import java.util.Map;

/*
!Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

!You may assume that each input would have exactly one solution, and you may not use the same element twice.

!You can return the answer in any order.
*/

public class Two_Sum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }
        return new int[] {}; // Return an empty array if no solution is found
    }
}

// TEST: nums=[2,7,11,15], target=9 -> [0,1]
// TEST: nums=[3,2,4], target=6 -> [1,2]
// TEST: nums=[3,3], target=6 -> [0,1]
