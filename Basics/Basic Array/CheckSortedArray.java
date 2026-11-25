//TODO: Check whether the given array is sorted in non-decreasing order
// Time: O(n) - single pass over adjacent pairs
// Space: O(1) - only loop variables
// SOLVE: boolean arraySortedOrNot(int[] arr, int n)

/*
! Given an array of n integers, determine whether it is sorted in non-decreasing order — every element must be less than or equal to the one after it. Return true if the array is sorted, false otherwise.
*/

/*
! Example: [1, 2, 2, 3] is sorted (true); [10, 20, 5] is not, because 20 > 5 (false).
*/

//! Walk the array once comparing each element with its right neighbour.
//! The moment arr[i] > arr[i+1] the order is broken — return false immediately (early exit).
//! If the loop finishes without a violation, the array is sorted. O(n) time, O(1) space.

public class CheckSortedArray {
    boolean arraySortedOrNot(int[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
}

// TEST: arr=[1,2,2,3], n=4 -> true
// TEST: arr=[10,20,5], n=3 -> false
// TEST: arr=[1,2,3], n=3 -> true
