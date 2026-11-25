//TODO: Print the Pattern5 pattern: inverted right-angled triangle of stars
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print an INVERTED right-angled triangle of stars: 5 rows where row i contains 6-i stars (shrinking from a full line of 5 to a single star).
*/

/*
! Expected output: `*****`, `****`, `***`, `**`, `*`.
*/

//! Inner loop counts down from 5 to i: row 1 prints 5 stars, row 5 prints 1.
//! Mirror of Pattern1 — shrinking instead of growing. O(n²) time, O(1) space.

public class Pattern5{
    public static void main(String[] args){
        for(int i=1; i<=5; i++){
            for(int j=5; j>=i; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// TEST:  -> *****\n****\n***\n**\n*
