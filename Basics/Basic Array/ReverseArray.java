//TODO: Reverse an array/List in place (two-pointer swap; Collections.reverse for List)
// Time: O(n) - each pair of elements swapped once (Collections.reverse: O(n))
// Space: O(1) - in-place, only a temp variable
// SOLVE: void reverseArray(int[] arr)

/*
! Given an array (or a List), reverse it in place — the first element becomes the last and vice versa, mirroring the whole sequence around its centre.
*/

/*
! Example: [1, 2, 3, 4] becomes [4, 3, 2, 1]. For Lists, Collections.reverse() does the same in one call.
*/

//! Two-pointer swap: L starts at index 0, R at the last index.
//! Swap arr[L] and arr[R], move L forward and R backward until they meet in the middle.
//! In place, O(n) time, O(1) space. The List variant just delegates to Collections.reverse(arr).

import java.util.Collections;
import java.util.List;

public class ReverseArray{
    public void CreverseArray(List<Integer> arr) {
        Collections.reverse(arr);
    }

    public void reverseArray(int[] arr) {
        int L = 0;
        int R = arr.length - 1;
        while (L < R) {
            int temp = arr[L];
            arr[L] = arr[R];
            arr[R] = temp;
            L++;
            R--;
        }
    }
}

// TEST: arr=[1,2,3,4] -> [4,3,2,1]
// TEST: arr=[1,2] -> [2,1]
