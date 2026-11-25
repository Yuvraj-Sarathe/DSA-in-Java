//TODO: Print the Pattern4 pattern: triangle where row number i is printed i times
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a right-angled triangle where row i contains its row number repeated i times.
*/

/*
! Expected output: `1`, `22`, `333`, `4444`, `55555`.
*/

//! Inner loop runs i times but prints i (the ROW number) every time — the printed value is constant within a row.
//! Contrast with Pattern2, which prints the column index j. O(n²) time, O(1) space.

public class Pattern4 {
    public static void main(String[] args){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

// TEST:  -> 1\n22\n333\n4444\n55555
