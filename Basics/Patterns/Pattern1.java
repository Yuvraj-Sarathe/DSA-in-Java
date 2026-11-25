//TODO: Print the Pattern1 pattern: right-angled triangle of stars (row i has i stars)
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a right-angled triangle of stars: 5 rows, where row i (1-indexed) contains exactly i stars.
*/

/*
! Expected output: `*`, `**`, `***`, `****`, `*****` — one line per row.
*/

//! Outer loop runs rows 1..5; inner loop j runs 1..i printing one `*` each — the classic nested-loop pattern warm-up.
//! `System.out.println()` after the inner loop ends each row. O(n²) prints for n rows, O(1) space.

public class Pattern1{
    public static void main(String[] args){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// TEST:  -> *\n**\n***\n****\n*****
