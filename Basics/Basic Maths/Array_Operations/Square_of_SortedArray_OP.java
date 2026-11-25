//TODO: Return sorted squares of a sorted array in O(n) with a two-pointer approach - LeetCode 977
// Time: O(n) - single pass filling from the largest end
// Space: O(n) - result array
// SOLVE: int[] sortedSquares(int[] nums)

/*
! Given an integer array nums sorted in non-decreasing order (possibly with negatives), return the squares of each number sorted non-decreasingly — in O(n) with two pointers.
*/

/*
! Example: [-4, -1, 0, 3, 10] → [0, 1, 9, 16, 100]; [-7, -3, 2, 3, 11] → [4, 9, 9, 11].
*/

public class Square_of_SortedArray_OP {
    public int[] sortedSquares(int[] nums) {
        //! Square each element and return sorted array in O(n) time
        //! Two-pointer approach: largest squares are at the ends (negative or positive)
        
        int n = nums.length;
        int[] sqr = new int[n];
        int l = 0; // Left pointer
        int r = n - 1; // Right pointer

        for(int i = n-1; i >= 0; i--){ // Fill result from largest to smallest
            int lsqr = nums[l] * nums[l]; // Square of leftmost
            int rsqr = nums[r] * nums[r]; // Square of rightmost

            if(lsqr > rsqr){ // Left square is larger
                sqr[i] = lsqr;
                l++; // Move left pointer right
            }
            else{ // Right square is larger or equal
                sqr[i] = rsqr;
                r--; // Move right pointer left
            }
        }
        return sqr; // Example: [-4,-1,0,3,10] → [0,1,9,16,100]
    }
}

// TEST: nums=[-4,-1,0,3,10] -> [0,1,3,9,16]
// TEST: nums=[-7,-3,2,3,11] -> [4,9,9,11]
