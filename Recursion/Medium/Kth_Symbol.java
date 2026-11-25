// SOLVE: int kthGrammar(int n, int k)
/* LEETCODE: 779 (Medium)
TODO: We build a table of n rows (1-indexed). We start by writing 0 in the 1st row. Now in every subsequent row, we look at the previous row and replace each occurrence of 0 with 01, and each occurrence of 1 with 10.

For example, for n = 3, the 1st row is 0, the 2nd row is 01, and the 3rd row is 0110.
Given two integer n and k, return the kth (1-indexed) symbol in the nth row of a table of n rows.
*/

/*
n=1 -> 0 (2^0) = length
n=2 -> 01 (2^1)
n=3 -> 0110 (2^2)

length = 2^(n-1)

* Every new row is just a copy of previous one for the first half and mirror of previous one for the second half

so if n=3 -> 0110
    n=4 -> 0110-mid-1001

mid = 2^(n-2)

*/

/*
! We build a table of n rows (1-indexed). Row 1 contains a single 0. In every subsequent row, each occurrence of 0 in the previous row is replaced by 01, and each occurrence of 1 is replaced by 10.
*/

/*
! Example: n = 3 gives rows 0, 01, 0110. Given n and k, return the kth (1-indexed) symbol in row n — without building the whole table.
*/

/*
! Constraints: 1 <= n <= 30, 1 <= k <= 2^(n-1).
*/

//! Recursive halving — the table never gets built: row n has length 2^(n-1), its first half is exactly row n-1, and its second half is row n-1 with every bit flipped.
//! Base case: n == 1 means the row is just "0" → return 0.
//! mid = 2^(n-2) is the length of row n-1. If k <= mid, we're in the copy half: the answer is kthGrammar(n-1, k), unchanged.
//! If k > mid, we're in the mirrored half: look up position k-mid in row n-1 and return the OPPOSITE bit (`== 0 ? 1 : 0`).
//! O(n) recursion depth, O(1) work per level. (Even faster: bit tricks show the answer is the popcount parity of k-1 — worth trying after the recursion clicks.)

class Solution {
    public int kthGrammar(int n, int k) {
        if (n == 1) return 0;
        
        int mid = (int) Math.pow(2, n - 2);
        
        if (k <= mid) {
            return kthGrammar(n - 1, k);
        }
        else {
            return kthGrammar(n - 1, k - mid) == 0 ? 1 : 0;
        }
    }
}

// TEST: n=1, k=1 -> 0
// TEST: n=2, k=1 -> 0
// TEST: n=4, k=5 -> 1
