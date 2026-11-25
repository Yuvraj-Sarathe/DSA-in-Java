//TODO: Check if a number is happy (reaches 1 under sum-of-squared-digits) using a visited set - LeetCode 202
// Time: O(log n) amortized - sequence of digit-square sums
// Space: O(k) - HashSet of visited values until a cycle is found
// SOLVE: boolean isHappy(int n)

/*
! A happy number eventually reaches 1 when you repeatedly replace it with the sum of the squares of its digits. Unhappy numbers fall into a cycle instead. Given n, return true if it is happy — HashSet cycle-detection version.
*/

/*
! Example: 19 → true (1²+9²=82 → 68 → 100 → 1); 1 → true; 2 → false.
*/

import java.util.*;

public class HappyNumber {
    //! Happy number are numbers that eventually reach 1 when iterated through a sequence of sum of squares of digits
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }

            n = sum;
        }

        return n == 1;
    }
}

// TEST: n=19 -> true
// TEST: n=1 -> true
// TEST: n=2 -> false
