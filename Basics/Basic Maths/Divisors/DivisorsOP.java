//TODO: Print all divisors of n using the naive 1..n scan (baseline approach)
// Time: O(n) - scan every number up to n
// Space: O(1) - only printing

/*
! Given a positive integer n, print all of its divisors — the naive baseline that simply tries every number from 1 to n.
*/

/*
! Example: n = 12 prints "1 2 3 4 6 12". Runs its own main (no stdin).
*/

//! For i in 1..n, print i when n % i == 0 — every candidate checked.
//! O(n) time, O(1) space. Compare with Divisors.java in the same folder: pairing i with n/i does the same job in O(√n).

public class DivisorsOP {
    public static void print_divisors(int n) {
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 12;
        print_divisors(n);
    }
}

// TEST:  -> 1 2 3 4 6 12
