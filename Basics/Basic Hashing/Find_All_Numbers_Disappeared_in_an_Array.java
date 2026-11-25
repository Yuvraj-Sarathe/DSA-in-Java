//TODO: Find all integers in [1,n] missing from an array of n integers where each value is in [1,n] - LeetCode 448
// Time: O(n) - build set + scan 1..n
// Space: O(n) - HashSet of present values
// SOLVE: List<Integer> findDisappearedNumbers(int[] nums)

/*
! Given an array nums of n integers where nums[i] is in the range [1, n], return an array of all the integers in the range [1, n] that do not appear in nums.
*/

//! Put every value into a HashSet, then sweep 1..n and collect the numbers the set does NOT contain — those are the disappeared ones.
//! The constraint values[i] ∈ [1, n] is what makes the range sweep meaningful.
//! O(n) time + O(n) space. The commented 'Better' variant swaps the set for a boolean exist[] array — same idea, less boxing. (The optimal O(1)-space trick marks visited indices by negating nums[value-1], worth knowing.)

import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Find_All_Numbers_Disappeared_in_an_Array {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        List<Integer> result = new java.util.ArrayList<>();
        for (int i = 1; i <= nums.length; i++) {
            if (!set.contains(i)) {
                result.add(i);
            }
        }
        return result;
    }
    /*
    * Better:

        int len = nums.length;

        List<Integer> res = new ArrayList<>();
        boolean exist[] = new boolean[len+1];

        for(int i:nums){
            exist[i] = true;
        }
        for(int i = 1; i <= len; i++){
            if(!exist[i]) res.add(i);
        }
        return res;
    
    */
}

// TEST: nums=[4,3,2,7,8,2,3,1] -> [5,6]
// TEST: nums=[1,1] -> [2]
