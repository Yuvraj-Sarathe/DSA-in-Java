//TODO: Find the highest and lowest frequency elements in an array
// Time: O(n) - one frequency pass + one pass over map entries
// Space: O(u) - HashMap of unique elements
// SOLVE: int[] findFrequency(int[] arr)

/*
! Problem Statement: Problem Statement: Given an array of size N. Find the highest and lowest frequency element.
*/

//! One HashMap counting pass, then a single sweep over its entries tracking both extremes at once.
//! Highest: count > maxFreq, ties broken toward the SMALLER element (count == maxFreq && element < maxEle).
//! Lowest: same pattern with minFreq, also tie-breaking to the smaller element. Returns [maxEle, minEle] — order matters for the tests.

import java.util.*;

public class Frequency_of_most_frequent_element {
    public int[] findFrequency(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];

        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0, minFreq = Integer.MAX_VALUE;
        int maxEle = Integer.MAX_VALUE, minEle = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int element = entry.getKey();
            int count = entry.getValue();

            // For highest frequency (tie-breaker: pick smaller element)
            if (count > maxFreq || (count == maxFreq && element < maxEle)) {
                maxFreq = count;
                maxEle = element;
            }

            // For lowest frequency (tie-breaker: pick smaller element)
            if (count < minFreq || (count == minFreq && element < minEle)) {
                minFreq = count;
                minEle = element;
            }
        }

        return new int[] { maxEle, minEle };
    }
}

// TEST: arr=[10,20,20,30,30,30] -> [30,10]
// TEST: arr=[5,5,2,2] -> [2,2]
