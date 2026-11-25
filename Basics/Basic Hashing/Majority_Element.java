//TODO: Return the element that appears more than n/2 times in an array - LeetCode 169
// Time: O(n) - one pass with early exit
// Space: O(u) - HashMap of frequencies
// SOLVE: int majorityElement(int[] nums)

//! Count each element with a HashMap as you walk the array, and compare its count against majorityCount = nums.length / 2 right away.
//! The moment any count exceeds n/2, return that element — early exit, no second pass needed.
//! Guaranteed to exist by the problem, so the trailing return -1 is unreachable. O(n) time, O(u) space. (Boyer–Moore voting does it in O(1) space — the natural follow-up.)

import java.util.HashMap;
import java.util.Map;
/*
! Given an array nums of size n, return the majority element.

! The majority element is the element that appears more than ⌊n / 2⌋ times.

!You may assume that the majority element always exists in the array.
*/

public class Majority_Element {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int majorityCount = nums.length / 2;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > majorityCount) {
                return num;
            }
        }
        return -1;
    }
}

// TEST: nums=[3,2,3] -> 3
// TEST: nums=[2,2,1,1,1,2,2] -> 2
