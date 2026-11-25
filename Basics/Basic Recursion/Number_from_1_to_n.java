//TODO: Print numbers from 1 to n using recursion (print after the recursive call)
// Time: O(n) - n recursive calls
// Space: O(n) - recursion stack

/*
! Print the numbers from 1 to n in ascending order on one line, using recursion. The order matters: recursion must happen BEFORE printing.
*/

/*
! Example: n = 5 prints "1 2 3 4 5".
*/

//! Recursion-first trick: call print(n - 1) before printing n.
//! The deepest call (1) prints first, and each level prints as the stack unwinds — producing ascending order.
//! Print after the recursive call = ascending; swap the two lines and you get descending (see Number_from_N_to_1).

import java.util.Scanner;

public class Number_from_1_to_n {
    public static void print(int n){
        if(n==0){
            return;
        }
        print(n-1);
        System.out.print(n + " ");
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
