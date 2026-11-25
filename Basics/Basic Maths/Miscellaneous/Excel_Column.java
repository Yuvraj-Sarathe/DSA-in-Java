//TODO: Convert an Excel column title (A, B, ..., AA) to its 1-based number - LeetCode 171 (base-26)
// Time: O(len) - one pass over the title
// Space: O(1) - only the result accumulator
// SOLVE: int titleToNumber(String columnTitle)

/*
! Given an Excel column title like "A", "AB", "ZY", return its 1-based column number: A=1, B=2, ..., Z=26, AA=27, AB=28, ZY=701. This is base-26 with digits 1..26 (no zero digit!).
*/

/*
! Example: "A" → 1; "AB" → 28; "ZY" → 701.
*/

public class Excel_Column {
    public int titleToNumber(String columnTitle) {
        //! Convert Excel column (A, B, Z, AA, AB...) to number (1, 2, 26, 27, 28...)
        //* Formula: Base-26 conversion → result = result*26 + (char-64)
        //& ASCII: A=65, so 'A'-64=1, 'B'-64=2, 'Z'-64=26
        
        int result = 0;
        
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 64); // Shift left in base-26, add digit
        }
        
        return result; // Example: "AB" → 1*26 + 2 = 28
    }
}

// TEST: columnTitle="A" -> 1
// TEST: columnTitle="AB" -> 28
// TEST: columnTitle="ZY" -> 701
