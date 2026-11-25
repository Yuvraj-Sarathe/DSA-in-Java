//TODO: Count the number of odd elements in an array
// Time: O(n) - one pass through the array
// Space: O(1) - only a counter
// SOLVE: int countOdd(int[] arr, int n)

/*
! Given an array of n integers, count how many of its elements are odd.
*/

/*
! Example: [1, 2, 3, 4, 5] has 3 odd elements (1, 3, 5); [2, 4, 6] has 0.
*/

//! Single pass over the array with a counter.
//! n % 2 != 0 identifies odd numbers (works for negatives too in Java: -3 % 2 == -1).
//! O(n) time, O(1) space.

public class CountOddELements {
    public int countOdd(int[] arr, int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                count++;
            }
        }
        return count;
    }
}

// TEST: arr=[1,2,3,4,5], n=5 -> 3
// TEST: arr=[2,4,6], n=3 -> 0
// TEST: arr=[7], n=1 -> 1
