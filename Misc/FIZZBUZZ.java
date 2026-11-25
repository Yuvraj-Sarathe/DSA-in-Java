//TODO: Return the FizzBuzz sequence for 1..n - LeetCode 412
// Time: O(n) - one pass
// Space: O(n) - output list
// SOLVE: List<String> fizzBuzz(int n)

/*
! Given an integer n, return the FizzBuzz sequence for 1..n as a string list where:
*/

/*
! answer[i] == "FizzBuzz" if i is divisible by 3 and 5; "Fizz" if divisible by 3 only; "Buzz" if divisible by 5 only; and the number itself as a string otherwise.
*/

//! One pass from 1 to n building the answer list.
//! Check i % 15 == 0 FIRST (divisible by both 3 and 5), then % 3, then % 5, else String.valueOf(i) — order matters, FizzBuzz must be tested before Fizz/Buzz.
//! O(n) time, O(n) output.

import java.util.*;

public class FIZZBUZZ {
    public List<String> fizzBuzz(int n) {
        List<String> answer = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            answer.add(
                i % 15 == 0 ? "FizzBuzz" :
                i % 3 == 0 ? "Fizz" :
                i % 5 == 0 ? "Buzz" :
                String.valueOf(i)
            );
        }
        return answer;
    }
}

// TEST: n=3 -> ["1","2","Fizz"]
// TEST: n=5 -> ["1","2","Fizz","4","Buzz"]
