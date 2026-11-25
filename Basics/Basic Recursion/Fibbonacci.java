//TODO: Compute the nth Fibonacci number with naive recursion (commented iterative O(n) alternative included) - LeetCode 509
// Time: O(2^n) - exponential re-computation (iterative alternative: O(n))
// Space: O(n) - recursion stack (iterative alternative: O(1))
// SOLVE: int fib(int n)

/*
! The Fibonacci numbers form the sequence 0, 1, 1, 2, 3, 5, 8... where each number is the sum of the two before it.
*/

/*
! Given n, return the nth Fibonacci number F(n) where F(0) = 0 and F(1) = 1.
*/

/*
! Example: n = 10 → 55.
*/

public class Fibbonacci {
    public int fib(int n) {
        //! Recursive Fibbonacci
        if(n<=1) return n;

        return fib(n-1) + fib(n-2);
        //! Looped Fibbonacci
        /*
        if(n<=1) return n;
        int f = 0;
        int s = 1;
        for(int i=1; i<=n; i++){
            int t = f+s;
            f=s;
            s=t;
        }
        return f;
        */
    }
}

// TEST: n=0 -> 0
// TEST: n=1 -> 1
// TEST: n=10 -> 55
