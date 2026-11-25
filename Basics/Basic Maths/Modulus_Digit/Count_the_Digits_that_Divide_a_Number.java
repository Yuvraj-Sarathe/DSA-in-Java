//TODO: Count digits of a number that divide the number evenly - LeetCode 2344
// Time: O(digits) - one pass over the digits
// Space: O(1) - only counters
// SOLVE: int countDigits(int num)

/*
! Given an integer num, count how many of its digits divide num evenly (leave remainder 0). Digits that are 0 don't count as divisors.
*/

/*
! Example: 7 → 1 (just 7); 121 → 2 (1 and 1 divide, 2 doesn't); 1248 → 4 (every digit divides it).
*/

//! Keep the original in temp (the loop destroys num), peel digits with % 10.
//! Count d when d != 0 && temp % d == 0 — the zero-digit guard is mandatory or you'd divide by zero.
//! O(digits) time, O(1) space.

public class Count_the_Digits_that_Divide_a_Number {
    public int countDigits(int num) {
        int count=0;
        // Store original number
        int temp=num;
        while(num>0){
            // Extract last digit
            int d = num%10;
            // Check if digit divides original number (skip zero)
            if(d!=0 && temp%d==0){
                count++;
            }
            num/=10;
        }
        return count;
    }
}

// TEST: num=7 -> 1
// TEST: num=121 -> 2
// TEST: num=1248 -> 4
