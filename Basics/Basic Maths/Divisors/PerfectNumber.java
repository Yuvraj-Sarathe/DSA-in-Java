//TODO: Check if a number equals the sum of its proper divisors using the naive approach
// Time: O(n) - scan 1..n-1 collecting divisors
// Space: O(n) - HashSet of divisors
// SOLVE: boolean checkPerfectNumber(int num)

/*
! A perfect number equals the sum of its proper divisors (divisors excluding itself). Given num, return true if it is perfect.
*/

/*
! Example: 28 → true (1 + 2 + 4 + 7 + 14 = 28); 6 → true (1 + 2 + 3); 12 → false. The naive version: scan every i from 1 to num-1.
*/

import java.util.*;

public class PerfectNumber {
    public boolean checkPerfectNumber(int num) {
        //! Perfect number are numbers that are equal to the sum of their proper divisors
        
        Set<Integer> seen = new HashSet<>();
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                seen.add(i);
            }
        }
        int sum=0;
        for (Integer n : seen) {
            sum += n;
        }
        return sum == num;
    }
}

// TEST: num=28 -> true
// TEST: num=6 -> true
// TEST: num=12 -> false
