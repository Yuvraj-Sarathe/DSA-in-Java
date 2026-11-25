//TODO: Find the sum of all elements of an array
// Time: O(n) - single accumulation pass
// Space: O(1) - only the sum variable
// SOLVE: int sum(int arr[], int n)

/*
! Given an array of n integers, return the sum of all its elements.
*/

/*
! Example: [1, 2, 3] → 6; [5, 10] → 15; an array of zeros → 0.
*/

//! Accumulate every element into a running sum in a single pass.
//! O(n) time, O(1) space.

public class SumArrayElements {
    public  int sum(int arr[], int n) {
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        return sum;
    }
}

// TEST: arr[]=[1,2,3], n=3 -> 6
// TEST: arr[]=[5,10], n=2 -> 15
// TEST: arr[]=[0,0,0], n=3 -> 0
