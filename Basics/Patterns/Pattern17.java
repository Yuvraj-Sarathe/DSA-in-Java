//TODO: Print the Pattern17 pattern: hourglass pattern - reverse pyramid + pyramid
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print the HOURGLASS pattern: an inverted pyramid sitting on top of a regular pyramid, both centered, with odd star counts 9-7-5-3-1 then 3-5-7-9 (n = 5).
*/

/*
! Expected output: `*********`, ` *******`, `  *****`, `   ***`, `    *`, `   ***`, `  *****`, ` *******`, `*********`.
*/

//! Upper half: i leading spaces then 2*(n-i)-1 stars (the reverse pyramid). Lower half starts at i = 1 — skipping the duplicate middle row — with n-i-1 spaces then 2*i+1 stars.
//! Two outer loops × two inner loops each; the in-file analysis tables give both halves' formulas.
//! O(n²) time, O(1) space.

public class Pattern17 {
    public static void main(String[] args) {
        int n = 5;
        
        /* ═══════════════════════════════════════════════════════════════
         * ⏳ HOURGLASS PATTERN - Reverse Pyramid + Pyramid
         * ═══════════════════════════════════════════════════════════════
         * Output (n=5):
         * *********
         *  *******
         *   *****
         *    ***
         *     *
         *    ***
         *   *****
         *  *******
         * *********
         * 
         * 🎯 ANALYSIS:
         * - TWO parts: upper (decreasing) + lower (increasing)
         * - Both parts are centered
         * - Stars follow ODD number pattern (9,7,5,3,1,3,5,7,9)
         * 
         * 🔧 UPPER HALF FORMULA:
         * Row | Spaces | Stars
         *  0  |   0    |   9    (2*5-1)
         *  1  |   1    |   7    (2*4-1)
         *  2  |   2    |   5    (2*3-1)
         *  3  |   3    |   3    (2*2-1)
         *  4  |   4    |   1    (2*1-1)
         * 
         * 📐 Spaces: i (increasing)
         * 📐 Stars: 2*(n-i)-1 (odd decreasing)
         * 
         * 🔧 LOWER HALF FORMULA:
         * Row | Spaces | Stars
         *  1  |   3    |   3    (2*1+1)
         *  2  |   2    |   5    (2*2+1)
         *  3  |   1    |   7    (2*3+1)
         *  4  |   0    |   9    (2*4+1)
         * 
         * 📐 Spaces: n-i-1 (decreasing)
         * 📐 Stars: 2*i+1 (odd increasing)
         * 
         * 💡 KEY: Two separate loops, each with 2 inner loops
         * ═══════════════════════════════════════════════════════════════
         */
        
        // 🔁 OUTER LOOP 1: Upper half (reverse pyramid)
        for(int i = 0; i < n; i++){
            // 🔁 INNER LOOP 1: Leading spaces (increasing)
            for(int j = 0; j < i; j++) System.out.print(" ");
            
            // 🔁 INNER LOOP 2: Stars (odd decreasing)
            for(int j = 0; j < 2*(n-i)-1; j++) System.out.print("*");
            
            System.out.println();
        }
        
        // 🔁 OUTER LOOP 2: Lower half (pyramid)
        // Start from 1 to avoid duplicate middle row
        for(int i = 1; i < n; i++){
            // 🔁 INNER LOOP 1: Leading spaces (decreasing)
            for(int j = 0; j < n-i-1; j++) System.out.print(" ");
            
            // 🔁 INNER LOOP 2: Stars (odd increasing)
            for(int j = 0; j < 2*i+1; j++) System.out.print("*");
            
            System.out.println();
        }
    }
}

// TEST:  -> *********\n *******\n  *****\n   ***\n    *\n   ***\n  *****\n *******\n*********
