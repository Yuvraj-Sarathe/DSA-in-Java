//TODO: Check if a number is a perfect number using the optimized sqrt-pairing approach
// Time: O(sqrt(n)) - only scan up to sqrt(n)
// Space: O(1) - only the running sum
// SOLVE: boolean checkPerfectNumber(int num)

/*
! A perfect number equals the sum of its proper divisors. Given num, return true if it is perfect — the optimized √n-pairing version.
*/

/*
! Example: 28 → true; 6 → true; 12 → false; num ≤ 1 → false.
*/

public class PerfectNumberOP {
    public boolean checkPerfectNumber(int num) {
        //! OPTIMIZED
        if (num <= 1) return false;
        
        int sum = 1;

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                sum += i; // Add divisor i
                
                // Add corresponding divisor num/i (avoid duplicates for perfect squares)
                if (i * i != num) {
                    sum += num / i;
                }
            }
        }
        
        return sum == num;
    }
}

// TEST: num=28 -> true
// TEST: num=6 -> true
// TEST: num=12 -> false
