//TODO: Compute the nth Tribonacci number with memoised recursion (commented iterative O(n)/O(1) alternative included) - LeetCode 1137
// Time: O(n) - memoised (naive recursion would be O(3^n))
// Space: O(n) - memo array + recursion stack (iterative alternative: O(1))
// SOLVE: int tribonacci(int n)

/*
! The Tribonacci sequence T(n) is defined as T(0) = 0, T(1) = T(2) = 1, and T(n) = T(n-1) + T(n-2) + T(n-3) for n >= 3.
*/

/*
! Given n, return the value of T(n). Example: T(4) = 4, T(25) = 1389537.
*/

public class Tribonnaci {
    //! Iterative
    /* 
    int x=0;
    int y=1;
    int z=1;
    int temp = 0;
    if(n==2 || n==1){
        return 1;
    }
    while(n>2){
        temp = x+y+z;
        x=y;
        y=z;
        z=temp;
        n--;
    }
    return temp;
    */
    //! Recursive
    public int tribonacci(int n) {
        int[] memo = new int[n + 1];
        return solve(n, memo);
    }

    private int solve(int n, int[] memo) {
        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;

        if (memo[n] != 0) return memo[n];

        memo[n] = solve(n - 1, memo) + solve(n - 2, memo) + solve(n - 3, memo);
        return memo[n];
    }
}

// TEST: n=0 -> 0
// TEST: n=4 -> 4
// TEST: n=25 -> 1389537
