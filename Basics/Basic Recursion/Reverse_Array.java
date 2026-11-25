//TODO: Reverse an array in place using two-pointer recursion (iterative version lives in ../Basic Array/ReverseArray.java)
// Time: O(n) - one swap per level
// Space: O(n) - recursion stack
// SOLVE: void reverseRecArray(int[] arr)

/*
! Reverse an integer array in place using two-pointer recursion (iterative version lives in Basics/Basic Array/ReverseArray.java). Nothing is returned — the array is mutated.
*/

/*
! Example: [1, 2, 3] becomes [3, 2, 1].
*/

//! Recursion replaces the while-loop: swap arr[L] and arr[R], recurse inward with L+1 / R-1.
//! Base case L >= R — pointers met in the middle, everything already swapped.
//! O(n) time, O(n) recursion stack.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Reverse_Array {

    public void reverseRecArray(int[] arr) {
        reverseHelper(arr, 0, arr.length - 1);
    }
    
    private void reverseHelper(int[] arr, int L, int R) {
        if (L >= R) return;
        int temp = arr[L];
        arr[L] = arr[R];
        arr[R] = temp;
        reverseHelper(arr, L + 1, R - 1);
    }
    
    /*
    Iterative Approach -> visit ../Basic Array/ReverseArray.java for the iterative (two-pointer / Collections.reverse) approach
    */
}

// TEST: arr=[1,2,3] -> [3,2,1]
// TEST: arr=[5,10] -> [10,5]
