//TODO: Find sum of all digits of a number
// SOLVE: int sumOfDigits(int n)

/*
! Find the sum of all digits of a number — and keep summing until a single digit remains (digital root).
*/

/*
! Example: 12345 → 1+2+3+4+5 = 15 → 1+5 = 6, so the answer is 6. 9875 → 29 → 11 → 2.
*/

//! A while-loop peels digits with % 10 and / 10 to build one digit-sum pass.
//! If that sum is still > 9, recurse on the sum — that's the "repeatedly" part of the problem.
//! Stops when a single digit is reached. Each pass is O(digits).

public class SumOfDigits {
    public int sumOfDigits(int n) {
        if (n == 0) return 0;
        
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        if (sum > 9) return sumOfDigits(sum);
        return sum;
    }
}

// TEST: n=5 -> 5
// TEST: n=12345 -> 6
// TEST: n=9875 -> 2
