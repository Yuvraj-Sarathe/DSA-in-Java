//TODO: Find all self-dividing numbers in [left, right] (divisible by each of their digits) - LeetCode 728
// Time: O((right-left+1) * digits) - check each number's digits
// Space: O(1) extra - result list excluded
// SOLVE: List<Integer> selfDividingNumbers(int left, int right)

/*
! A self-dividing number is divisible by EVERY one of its digits, and contains no digit 0. Given a range [left, right], return all self-dividing numbers in it as a list.
*/

/*
! Example: [1, 22] → [1, 2, 3, 4, 5, 6, 8, 9, 11, 12, 15, 22]; [47, 85] → [48, 55, 66, 88]. Note: 128 qualifies (128 % 1 = 0, % 2 = 0, % 8 = 0).
*/

import java.util.*;

public class Self_Dividing_number {
    public List<Integer> selfDividingNumbers(int left, int right) {
        //! Find all self-dividing numbers in range [left, right]
        //! Self-dividing: divisible by each of its digits (e.g., 128: 128%1=0, 128%2=0, 128%8=0)
        
        List<Integer> result = new ArrayList<>();
        
        for (int i = left; i <= right; i++) {
            if (isSelfDividing(i)) {
                result.add(i);
            }
        }
        return result;
    }

    
    private boolean isSelfDividing(int i) {
        int temp = i;
        
        while (temp > 0) {
            int digit = temp % 10; // Extract last digit
            
            if (digit == 0 || i % digit != 0) { // Contains 0 or not divisible
                return false;
            }
            temp /= 10; // Remove last digit
        }
        return true;
    }
}

// TEST: left=1, right=22 -> [1,2,3,4,5,6,8,9,11,12,15,22]
// TEST: left=47, right=85 -> [48,55,66,88]
