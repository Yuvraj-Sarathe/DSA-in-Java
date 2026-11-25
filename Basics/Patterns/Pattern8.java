//TODO: Print the Pattern8 pattern: diamond of stars (increasing then decreasing half-rows)
// Time: O(rows * cols) - nested loops print every cell
// Space: O(1) - only loop counters

/*
! Print a diamond shape WITHOUT leading spaces: 2n rows (n = 5 gives 10), where the star count rises 1..n then falls back to 1 — and the very first row is empty (0 stars).
*/

/*
! Expected output: an empty line, then `* `, `* * `, `* * * `, `* * * * `, `* * * * * `, then the mirror counts 4, 3, 2, 1.
*/

//! Clever single outer loop: row runs 0..2n-1, and stars-per-row = `row > n ? 2n - row : row` — a ternary that mirrors the second half back down without a second loop.
//! Stars print with a trailing space (`"* "`) giving the airy look; no space management needed.
//! Compare with Pattern10, which adds centering spaces to this same skeleton.

public class Pattern8 {
	public static void main(String[] args) {
		int n=5;
		for(int row=0; row<2*n; row++)
        {
		    int totalcolinrow = row>n?2*n-row:row;
		    for(int col=0; col<totalcolinrow; col++)
        {
		    System.out.print("* ");
		}
		System.out.println();
		}
	}
}

// TEST:  -> \n* \n* * \n* * * \n* * * * \n* * * * * \n* * * * \n* * * \n* * \n*
