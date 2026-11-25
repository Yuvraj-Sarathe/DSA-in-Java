//TODO: Print numbers from n down to 1 using recursion (print before the recursive call)
// Time: O(n) - n recursive calls
// Space: O(n) - recursion stack

/*
! Print the numbers from n down to 1 in descending order on one line, using recursion. Here the printing happens BEFORE the recursive call.
*/

/*
! Example: n = 5 prints "5 4 3 2 1".
*/

//! Print-then-recurse: print n, then call print(n - 1).
//! Base case n == 0 stops the chain.
//! Mirror image of Number_from_1_to_n — same O(n)/O(n), only the line order differs.

import java.util.Scanner;

public class Number_from_N_to_1{
    public static void print(int n){
        if(n==0){
            return;
        }
        System.out.print(n + " ");
        print(n-1);
    }

    public static void main(String[] args){
        int n;
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        print(n);
        sc.close();
    }
}
