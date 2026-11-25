//TODO: Print a name n times using recursion
// Time: O(n) - n recursive calls
// Space: O(n) - recursion stack

/*
! Print a given name exactly n times, one per line, using recursion instead of a loop. Reads n from stdin.
*/

/*
! Example: n = 3 prints the name on 3 lines.
*/

//! Countdown recursion: print the name, then recurse with n - 1.
//! Base case n == 0 returns without printing — the recursion depth is the loop counter.
//! O(n) time and stack.

import java.util.*;
public class Name_N_times {

    public static void print(String name, int n){
        if(n==0){
            return;
        }
        System.out.println(name);
        print(name, n-1);
    }

    public static void main(String[] args){
        int n;
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        print("Yuvraj", n);
        sc.close();
    }
}