//TODO: Return the sum of the maximum and minimum element frequencies in an array
// Time: O(n) - frequency pass + pass over frequencies
// Space: O(u) - HashMap of unique elements
// SOLVE: static int getFrequencySum(int[] arr)

/*
! Given an array of integers, return the sum of the HIGHEST and LOWEST frequency among its elements.
*/

/*
! Example: [1, 2, 2, 3, 3, 3] → max frequency 3 (for 3) + min frequency 1 (for 1) = 4. [5, 5, 5, 5] → 4 + 4 = 8. [1, 2, 3] → 1 + 1 = 2.
*/

//! Build the frequency map in one pass.
//! Sweep the map's VALUES (not keys) tracking maxFreq and minFreq.
//! Return maxFreq + minFreq. O(n) time, O(u) space; empty/null array returns 0.

import java.util.HashMap;
import java.util.Map;

public class FrequencySum {
    public static int getFrequencySum(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        // Count the frequency of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int minFreq = Integer.MAX_VALUE;

        // Find the highest and lowest frequencies
        for (int freq : frequencyMap.values()) {
            if (freq > maxFreq) {
                maxFreq = freq;
            }
            if (freq < minFreq) {
                minFreq = freq;
            }
        }

        // Return the sum of the max and min frequencies
        return maxFreq + minFreq;
    }
}

// TEST: arr=[1,2,2,3,3,3] -> 4
// TEST: arr=[5,5,5,5] -> 8
// TEST: arr=[1,2,3] -> 2
