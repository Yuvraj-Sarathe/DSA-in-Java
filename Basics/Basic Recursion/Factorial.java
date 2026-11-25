//TODO: Compute n! using recursion (base case 0! = 1)
// Time: O(n) - n recursive calls
// Space: O(n) - recursion stack

/*
! Compute the factorial of a number n (n! = n × (n-1) × ... × 1) using recursion, reading n from stdin and printing the result.
*/

/*
! Example: 5! = 120. Base case: 0! = 1.
*/

/*
! This file reads input with Scanner, so it is meant to be run as its own main — no harness cases.
*/

//! Classic functional recursion: fact(n) = n * fact(n - 1).
//! Base case n == 0 returns 1, which stops the chain and lets the multiplications unfold.
//! O(n) calls, O(n) recursion stack.

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        System.out.println(fact(n));
        sc.close();
    }
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        return n*fact(n-1);
    }
}