//TODO: Print the Pattern6 pattern: inverted triangle of descending row counts with numbers 1..i
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print an inverted triangle of ascending numbers: row 1 prints 1..5, and each next row drops the last number.
*/

/*
! Expected output: `12345`, `1234`, `123`, `12`, `1`.
*/

//! Outer loop counts DOWN from 5 to 1 — the outer variable itself is the row length here.
//! Inner loop always prints 1..i ascending. O(n²) time, O(1) space.

public class Pattern6{
    public static void main(String[] args){
        for(int i=5; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// TEST:  -> 12345\n1234\n123\n12\n1
