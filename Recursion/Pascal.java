//TODO: Generate Pascal's triangle of numRows with recursion - LeetCode 118
// Time: O(n^2) - build all rows
// Space: O(n^2) - the returned triangle

/*
! Given an integer numRows, return the first numRows of Pascal's triangle. In Pascal's triangle, each number is the sum of the two numbers directly above it, and every row starts and ends with 1.
*/

/*
! Example: numRows = 5 → [[1], [1,1], [1,2,1], [1,3,3,1], [1,4,6,4,1]].
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Pascal {
    //! Recursion

    public static void main(String[] args) {
        Pascal p = new Pascal();
        System.out.println(p.generate(5));
    }

    public List<List<Integer>> generate(int numRows) {
        if (numRows == 0) return new ArrayList<>();

        List<List<Integer>> triangle = generate(numRows - 1);
        
        if (numRows == 1) {
            triangle.add(Arrays.asList(1));
            return triangle;
        }

        List<Integer> prevRow = triangle.get(numRows - 2);
        List<Integer> newRow = new ArrayList<>();
        
        newRow.add(1);
        for (int i = 1; i < numRows - 1; i++) {
            newRow.add(prevRow.get(i - 1) + prevRow.get(i));
        }
        
        newRow.add(1);
        
        triangle.add(newRow);
        return triangle;
    }
    //! Iterative
    /*
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
    
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
    
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    
                    int left = triangle.get(i - 1).get(j - 1);
                    int right = triangle.get(i - 1).get(j);
                    row.add(left + right);
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
    */
}

// TEST:  -> [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
