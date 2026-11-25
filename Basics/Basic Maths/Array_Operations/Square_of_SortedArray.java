//TODO: Return sorted squares of a sorted array using the square-then-sort approach - LeetCode 977
// Time: O(n log n) - Collections.sort on the squares
// Space: O(n) - ArrayList of squares
// SOLVE: int[] sortedSquares(int[] nums)

/*
! Given an integer array nums sorted in non-decreasing order (possibly with negatives), return an array of the squares of each number, also sorted in non-decreasing order. This file is the square-then-sort baseline.
*/

/*
! Example: [-4, -1, 0, 3, 10] → [0, 1, 9, 16, 100]; [-7, -3, 2, 3, 11] → [4, 9, 9, 11].
*/

//! Square every element into an ArrayList, then Collections.sort it.
//! Correct but ignores the input's sortedness — O(n log n) instead of O(n).
//! The two-pointer O(n) version lives in Square_of_SortedArray_OP.java: the biggest squares come from the array's two ENDS.

import java.util.*;

public class Square_of_SortedArray {
    public int[] sortedSquares(int[] nums) {
        ArrayList<Integer> sqr = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            int square=nums[i]*nums[i];
            sqr.add(square);
        }
        Collections.sort(sqr);
        int[] result = new int[sqr.size()];
        for (int i = 0; i < sqr.size(); i++) {
            result[i] = sqr.get(i);
        }
        
        return result;
    }
}

// TEST: nums=[-4,-1,0,3,10] -> [0,1,3,9,16]
// TEST: nums=[-7,-3,2,3,11] -> [4,9,9,11]
