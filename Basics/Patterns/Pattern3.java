//TODO: Print the Pattern3 pattern: triangle of descending numbers (i..1) on each row
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a right-angled triangle where row i contains the numbers i down to 1 in descending order.
*/

/*
! Expected output: `1`, `21`, `321`, `4321`, `54321`.
*/

//! Inner loop counts DOWN: j from i to 1 — row i starts at its own row number and walks back to 1.
//! Everything else identical to Pattern2. O(n²) time, O(1) space.

public class Pattern3 {
    public static void main(String[] args){
        for(int i=1;i<=5;i++){
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// TEST:  -> 1\n21\n321\n4321\n54321
