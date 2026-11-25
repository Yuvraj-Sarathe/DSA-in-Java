//TODO: Print the Pattern13 pattern: Floyd's triangle - sequential numbers
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print Floyd's triangle: a left-aligned triangle where the numbers run SEQUENTIALLY across rows — 1, then 2 3, then 4 5 6, and so on.
*/

/*
! Expected output: `1 `, `2 3 `, `4 5 6 `, `7 8 9 10 `, `11 12 13 14 15 `.
*/

//! Key idea: an external counter `num` declared OUTSIDE the loops, printed and incremented per cell (`num++`) — it persists across rows.
//! Row i still runs exactly i cells; only the printed value changes from anything row-derived to the running counter.
//! O(n²) time, O(1) space.

public class Pattern13 {
    public static void main(String[] args) {
        int n = 5, num = 1;
        
        /* ═══════════════════════════════════════════════════════════════
         * 🔢 FLOYD'S TRIANGLE - Sequential Numbers
         * ═══════════════════════════════════════════════════════════════
         * Output (n=5):
         * 1 
         * 2 3 
         * 4 5 6 
         * 7 8 9 10 
         * 11 12 13 14 15 
         * 
         * 🎯 ANALYSIS:
         * - Left-aligned triangle
         * - Numbers are sequential (1,2,3,4...)
         * - Each row has increasing count of numbers
         * 
         * 🔧 PATTERN:
         * Row | Count | Numbers
         *  1  |   1   | 1
         *  2  |   2   | 2,3
         *  3  |   3   | 4,5,6
         *  4  |   4   | 7,8,9,10
         *  5  |   5   | 11,12,13,14,15
         * 
         * 💡 KEY: Use EXTERNAL counter that persists across rows
         *         Increment after each print (num++)
         * ═══════════════════════════════════════════════════════════════
         */
        
        // 🔁 OUTER LOOP: Row number (1 to n)
        for(int i = 1; i <= n; i++){
            
            // 🔁 INNER LOOP: Print 'i' numbers in row 'i'
            for(int j = 1; j <= i; j++){
                System.out.print(num++ + " ");  // Print and increment counter
            }
            System.out.println();
        }
    }
}

// TEST:  -> 1 \n2 3 \n4 5 6 \n7 8 9 10 \n11 12 13 14 15
