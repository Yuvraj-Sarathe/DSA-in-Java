//TODO: Find the sum of the first n natural numbers using functional and parameterised recursion (GFG)
// Time: O(n) - n recursive calls
// Space: O(n) - recursion stack

// GFG: https://www.geeksforgeeks.org/dsa/program-find-sum-first-n-natural-numbers/

//! Functional: printSum(n) = n + printSum(n-1), base case 0 → the return value accumulates as the stack unwinds.
//! Parameterised: printSumParam(n, sum) carries the running total DOWN the stack and prints it at the base case.
//! Same O(n)/O(n) — the exercise is about the two recursion styles, not efficiency.

import java.util.Scanner;
public class Sum_till_N {
    public static int printSum(int n){
        //* Functional Recursion
        if(n==0){
            return 0;
        }
        return n + printSum(n-1);
    }

    public static void printSumParam(int n, int sum){
        //* Parameterised Recursion
        if(n==0){
            System.out.println(sum);
            return;
        }
        printSumParam(n-1, sum+n);
    }

    public static void main(String[] args){
        int n;
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        System.out.println(printSum(n));
        printSumParam(n, 0);
        sc.close();
    }
}

/*
! FARBETTER:

* return n * (n + 1) / 2;

*/
