//TODO: Given an array nums, find the sum of elements of array using recursion.
// SOLVE: int arraySum(int[] nums)

/*
! Given an array of integers, compute the sum of all its elements using recursion.
*/

/*
! Example: [1, 2, 3, 4, 5] → 15; an empty array → 0.
*/

//! Functional recursion over the index: nums[index] + sum(nums, index + 1).
//! Base case: index >= length contributes 0 — that's the empty suffix.
//! O(n) time, O(n) stack.

public class SumOfArrayElements2 {
    public int arraySum(int[] nums) {
        return sum(nums, 0);
    }

    int sum(int[] nums, int index){
        if(index >= nums.length){
            return 0;
        }
        return nums[index] + sum(nums, index+1);
    }
}

// TEST: nums=[1,2,3,4,5] -> 15
// TEST: nums=[] -> 0
// TEST: nums=[10] -> 10
