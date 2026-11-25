//TODO: Check if an array can be rearranged into an arithmetic progression - LeetCode 1502
// Time: O(n log n) - sorting dominates
// Space: O(1) - in-place sort (O(log n) sort stack)
// SOLVE: boolean canMakeArithmeticProgression(int[] arr)

/*
! Given an array of integers, return true if the elements can be REARRANGED to form an arithmetic progression — a sequence where the difference between consecutive elements is constant.
*/

/*
! Example: [3, 5, 1] → true (rearranged: 1, 3, 5, common difference 2); [1, 2, 4] → false; arrays with ≤ 2 elements are always true.
*/

//! Sort the array — the candidate AP order is just sorted order.
//! Fix diff = arr[1] - arr[0], then verify every consecutive pair matches it.
//! First mismatch → false; full pass → true. O(n log n) for the sort, O(1) extra.

import java.util.*;

public class AP {
    public boolean canMakeArithmeticProgression(int[] arr) {
        //~ Arrays with ≤2 elements always form AP
        if(arr.length <= 2) {
            return true;
        }
        //* Sort to arrange in order
        Arrays.sort(arr);
        int diff = arr[1]-arr[0];
        //* Check if all consecutive differences match after finding difference
        for(int i=2; i<arr.length; i++){
            if(diff!=arr[i]-arr[i-1]){
                return false;
            }
        }
        return true;
    }
}

// TEST: arr=[3,5,1] -> true
// TEST: arr=[1,2,4] -> false
// TEST: arr=[1] -> true
