//TODO: Count the number of digits in a positive integer
// Time: O(digits) - one division per digit (O(log_10 n))
// Space: O(1) - only the counter
// SOLVE: int countDigits(int n)

/*
! Given a positive integer, count how many digits it has.
*/

/*
! Example: 123 → 3; 7 → 1; 9482 → 4.
*/

//! Keep dividing by 10; each division removes the last digit, so the number of divisions equals the digit count.
//! The file's own comment notes the shortcut: count == log₁₀(n) + 1.
//! O(digits) = O(log₁₀ n) time, O(1) space.

public class Count_Digits {
    public int countDigits(int n) {
        int count = 0;
        // Remove last digit each iteration
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
        // count==log 10 (N) + 1 
    }
}

// TEST: n=123 -> 3
// TEST: n=7 -> 1
// TEST: n=9482 -> 4
