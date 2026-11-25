//TODO: Check if a number equals the sum of the cubes of its digits
// Time: O(digits) - one pass over the digits
// Space: O(1) - only sum and temp
// SOLVE: static boolean armstrongNumber(int n)

/*
! An Armstrong number equals the sum of the CUBES of its digits. Given n, check whether it is one.
*/

/*
! Example: 153 → true (1³ + 5³ + 3³ = 1 + 125 + 27 = 153); 154 → false; 371 → true.
*/

public class Armstrong_Number {
    static boolean armstrongNumber(int n) {
        //! Armstrong number are numbers that are equal to the sum of cubes of their digits
        int sum = 0;
        int temp = n;
        while(n>0){
            int digit = n%10;
            sum = sum+(digit*digit*digit); 
            n=n/10;
        }
        return sum==temp;
    }
}

// TEST: n=153 -> true
// TEST: n=154 -> false
// TEST: n=371 -> true
