//TODO: Print the Pattern7 pattern: centered pyramid of stars (2*i-1 stars per row)
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a centered pyramid of stars: 5 rows where row i has (5 - i) leading spaces followed by (2*i - 1) stars.
*/

/*
! Expected output: `    *`, `   ***`, `  *****`, ` *******`, `*********`.
*/

//! Two inner loops per row: first print n - i spaces, then print 2*i - 1 stars — the odd counts 1, 3, 5, 7, 9 are what keep the pyramid symmetric.
//! O(n²) time, O(1) space.

public class Pattern7{
    public static void main(String[] args){
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <=5-i; j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// TEST:  ->     *\n   ***\n  *****\n *******\n*********
