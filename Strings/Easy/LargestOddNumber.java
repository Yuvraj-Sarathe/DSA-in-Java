//TODO: Return the longest substring (prefix) of num that represents an odd number; "" if no odd digit exists - LeetCode 1903
// Time: O(n) - one right-to-left scan
// Space: O(n) - substring copy of the result
// SOLVE: String largestOddNumber(String num)

/*
! You are given a large integer represented as a string num. Return the longest substring of num that is an odd number — which is always a prefix — or an empty string "" if no odd digit exists at all.
*/

/*
! Examples: "52" → "5"; "4206" → "" (no odd digits); "35427" → "35427".
*/

//! Key insight: a number is odd iff its LAST digit is odd — so the largest odd substring is the prefix ending at the rightmost odd digit.
//! Scan from right to left; the first odd digit at index i means num.substring(0, i+1) is the answer.
//! If the scan finds nothing, return "". O(n) time, O(n) for the substring copy.

public class LargestOddNumber {
        public String largestOddNumber(String num) {
            // Traverse from right to left
            for (int i = num.length() - 1; i >= 0; i--) {
                // Check if the current character represents an odd digit
                if ((num.charAt(i) - '0') % 2 != 0) {
                    return num.substring(0, i + 1);
                }
            }
            // Return empty string if no odd digit is found
            return "";
        }
}

// TEST: num="52" -> 5
// TEST: num="4206" -> ""
// TEST: num="35427" -> 35427
