//TODO: Print the Pattern9 pattern: inverted centered pyramid of stars
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print an INVERTED centered pyramid of stars: 5 rows where row i (0-indexed) has i leading spaces and 2*(5-i)-1 stars.
*/

/*
! Expected output: `*********`, ` *******`, `  *****`, `   ***`, `    *`.
*/

//! Spaces grow with i while the star count shrinks along 2*(row - i) - 1: 9, 7, 5, 3, 1 — the odd formula again, mirrored from Pattern7.
//! One spaces loop + one stars loop per row. O(n²) time, O(1) space.

public class Pattern9 {
    public static void main(String[] args){
        int row = 5;
        for(int i = 0; i < row; i++){
            for(int j = 0; j < i; j++){
                System.out.print(" ");
            }
            for(int k = 0; k < 2*(row-i)-1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// TEST:  -> *********\n *******\n  *****\n   ***\n    *
