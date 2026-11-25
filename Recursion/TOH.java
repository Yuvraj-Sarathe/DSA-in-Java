//TODO: Solve Tower of Hanoi for n disks printing each move
// Time: O(2^n - 1) - minimal number of moves
// Space: O(n) - recursion stack
// SOLVE: static void towerOfHanoi(int n, char src, char to, char help)

/*
! Tower of Hanoi: move n disks from rod A to rod B using rod C as help. Only one disk moves at a time, only the top disk of a stack can move, and a larger disk may never sit on a smaller one. Print every move and the total move count. Reads n from stdin.
*/

/*
! A perfect solution always takes 2^n - 1 moves.
*/

//! The three-step recursion: move n-1 disks A→C (help = B), move disk n A→B, move n-1 disks C→B (help = A).
//! Base case n == 1 is a single printed move.
//! Recurrence T(n) = 2·T(n-1) + 1 → O(2^n) moves, O(n) stack. Uses JDK 25's IO.println and an instance main — run this file as its own main, not through the harness.

import java.util.Scanner;
public class TOH {
    private static int stepCount = 0;

    public static void towerOfHanoi(int n, char src, char to, char help){

        if(n==1){
            stepCount++;
            IO.println("Disk " + n + " moved from " + src + " to " + to);
            return;
        }
        
        towerOfHanoi(n-1, src, help, to);
        stepCount++;
        IO.println("Disk " + n + " moved from " + src + " to " + to);

        towerOfHanoi(n-1, help, to, src);
    }

    void main(){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter the number of disks: ");
        int n = sc.nextInt();
        towerOfHanoi(n, 'A', 'B', 'C');
        IO.println("Total number of moves: " + stepCount);
        sc.close();
    }

}

// TEST: n=1, src='A', to='B', help='C' -> Disk 1 moved from A to B
// TEST: n=2, src='A', to='B', help='C' -> Disk 1 moved from A to C\nDisk 2 moved from A to B\nDisk 1 moved from C to B
