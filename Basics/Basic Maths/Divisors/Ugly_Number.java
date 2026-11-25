//TODO: Check if a number is ugly (only prime factors 2, 3, 5) - LeetCode 263
// Time: O(log n) - repeatedly divide by 2, 3, 5
// Space: O(1) - fixed factor array
// SOLVE: boolean isUgly(int n)

/*
! An ugly number is a positive integer whose only prime factors are 2, 3 or 5. Given n, return true if n is ugly.
*/

/*
! Example: 6 → true (2·3); 14 → false (has prime factor 7); 1 → true (no prime factors at all); n ≤ 0 → false.
*/

public class Ugly_Number {
    public boolean isUgly(int n) {
        //!UGLY NUMBER are numbers that are divisible by only 2, 3, 5
        if(n<=0){
            return false;
        }
        int[] fact = {2, 3, 5};
        for(int f : fact){
            while(n%f==0){
                n/=f;
            }
        }
        return n==1;
    }
}

// TEST: n=6 -> true
// TEST: n=14 -> false
// TEST: n=1 -> true
