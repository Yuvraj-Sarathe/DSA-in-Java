//TODO: Find pivot x where sum(1..x) == sum(x..n) - LeetCode 2485 (perfect-square check)
// Time: O(1) - arithmetic + one sqrt
// Space: O(1) - no extra structures
// SOLVE: int pivotInteger(int n)

/*
! Find the pivot integer x of n: the value where the sum of 1..x equals the sum of x..n. Return x, or -1 if no pivot exists.
*/

/*
! Example: n = 8 → 6 (1+2+3+4+5+6 = 21 = 6+7+8); n = 1 → 1; n = 4 → -1.
*/

public class PivotInt {
    public int pivotInteger(int n) {
        //! Find pivot x where: sum(1 to x) = sum(x to n)
        //* Formula: x(x+1)/2 = totalSum - x(x-1)/2
        // Simplifies to: x² = totalSum
        
        int totalSum = n * (n + 1) / 2; // Sum of 1 to n
        
        int x = (int) Math.sqrt(totalSum); // Check if totalSum is a perfect square
        
        if (x * x == totalSum) { // If yes, x is the pivot!
            return x;
        }
        
        return -1; // No pivot exists
    }
}

// TEST: n=8 -> 6
// TEST: n=1 -> 1
// TEST: n=4 -> -1
