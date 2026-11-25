//TODO: Print the Pattern2 pattern: triangle of numbers 1..i on each row
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a right-angled triangle where row i contains the numbers 1 through i in ascending order.
*/

/*
! Expected output: `1`, `12`, `123`, `1234`, `12345`.
*/

//! Same two-loop skeleton as Pattern1, but the inner loop prints j (the column index) instead of a star.
//! Row i prints 1..i, so the inner bound is j <= i. O(n²) time, O(1) space.


public class Pattern2 {
    public static void main(String[] args){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// TEST:  -> 1\n12\n123\n1234\n12345
