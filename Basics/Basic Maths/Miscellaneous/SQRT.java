//TODO: Compute integer square root using Newton's method - LeetCode 69
// Time: O(log x) - quadratic convergence of Newton iteration
// Space: O(1) - only the guess variable
// SOLVE: int mySqrt(int x)

/*
! Given a non-negative integer x, compute and return its integer square root — floor(√x) — WITHOUT using Math.sqrt or any built-in exponent. Newton's method version.
*/

/*
! Example: x = 4 → 2; x = 8 → 2 (since √8 ≈ 2.83 truncates); x = 0 → 0.
*/

public class SQRT{
    public int mySqrt(int x) {
        if (x < 2) return x;

        long r = x;
        while (r * r > x) {
            // Newton's formula: r = (r + x/r) / 2
            r = (r + x / r) / 2;
        }
        return (int) r;
        //! (int) Math.sqrt(x) is cheating!
    }
}

// TEST: x=4 -> 2
// TEST: x=8 -> 2
// TEST: x=0 -> 0
