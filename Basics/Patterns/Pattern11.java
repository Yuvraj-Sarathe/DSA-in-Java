//TODO: Print the Pattern11 pattern: hollow rectangle - border stars only
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a HOLLOW rectangle: 5 rows × 7 columns where only the border carries stars — first/last row and first/last column — and the interior is blank.
*/

/*
! Expected output: `* * * * * * * `, three rows of `*           *`, then `* * * * * * *`.
*/

//! Per-cell condition inside the double loop: `i == 0 || i == rows-1 || j == 0 || j == cols-1` prints a star, anything else prints spaces.
//! First pattern in the set that needs an IF rather than pure counting loops. O(rows × cols) time, O(1) space.

public class Pattern11 {
    public static void main(String[] args) {
        int rows = 5, cols = 7;
        
        /* ═══════════════════════════════════════════════════════════════
         * 🔲 HOLLOW RECTANGLE - Border Only Pattern
         * ═══════════════════════════════════════════════════════════════
         * Output (5x7):
         * * * * * * * * 
         * *           * 
         * *           * 
         * *           * 
         * * * * * * * *
         * 
         * 🎯 ANALYSIS:
         * - Simple 2D grid (rows x cols)
         * - Print stars ONLY at borders
         * - Print spaces for interior
         * 
         * 🔧 BORDER CONDITIONS:
         * - First row (i == 0)
         * - Last row (i == rows-1)
         * - First column (j == 0)
         * - Last column (j == cols-1)
         * 
         * 💡 KEY CONCEPT: Use IF condition to check borders
         * ═══════════════════════════════════════════════════════════════
         */
        
        // 🔁 OUTER LOOP: Iterate through rows
        for(int i = 0; i < rows; i++){
            
            // 🔁 INNER LOOP: Iterate through columns
            for(int j = 0; j < cols; j++){
                
                // ✅ CONDITION: Check if current position is on border
                if(i == 0 || i == rows-1 || j == 0 || j == cols-1)
                    System.out.print("* ");  // Border: print star
                else
                    System.out.print("  ");  // Interior: print space
            }
            System.out.println();
        }
    }
}

// TEST:  -> * * * * * * * \n*           * \n*           * \n*           * \n* * * * * * *
