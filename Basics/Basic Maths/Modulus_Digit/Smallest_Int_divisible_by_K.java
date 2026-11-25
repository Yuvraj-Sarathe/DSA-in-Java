//TODO: Find the length of the smallest repunit (1, 11, 111, ...) divisible by k, or -1 - LeetCode 1015
// Time: O(k) - at most k remainders before one repeats
// Space: O(1) - only remainder and count
// SOLVE: int smallestRepunitDivByK(int k)

/*
! Given a positive integer k, return the LENGTH of the smallest number made only of 1s (a repunit: 1, 11, 111, ...) that is divisible by k, or -1 if none exists.
*/

/*
! Example: k = 1 → 1; k = 2 → -1 (repunits are odd); k = 3 → 3 (111 = 3 × 37).
*/

public class Smallest_Int_divisible_by_K {
    public int smallestRepunitDivByK(int k) {
        //! Find smallest repunit (1, 11, 111, 1111...) divisible by k
        //! Repunits ending in 0 or 5 are impossible (divisibility rules)
        
        if(k % 2 == 0 || k % 5 == 0){
            return -1; // No repunit can be divisible
        }
        
        int rem = 1; // Start with repunit "1"
        int count = 1;
        
        while(rem % k != 0){ // Keep building until divisible
            rem = (rem * 10 + 1) % k; // Build next: 1→11→111... (modular arithmetic)
            //* Modular arithmetic: (a*b + c) % k = ((a%k * b%k) + c%k) % k 
            count++;
        }
        
        return count;
    }
}

// TEST: k=1 -> 1
// TEST: k=2 -> -1
// TEST: k=3 -> 3
