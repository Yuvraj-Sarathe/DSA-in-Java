//TODO: Find the element with the second-highest frequency in an array
// Time: O(n) - one frequency pass + one scan over map values
// Space: O(u) - HashMap of unique elements
// SOLVE: static int getSecondMostFrequent(int[] arr)

/*
! Given an array of integers, find the element with the SECOND highest frequency. If no such element exists (all elements occur the same number of times, or fewer than 2 distinct frequencies), return -1.
*/

/*
! Example: [5, 5, 5, 3, 3, 1] → 3 (5 has frequency 3 — first; 3 has frequency 2 — second). [1, 2, 2, 3, 3, 3] → 2. [7, 7, 7, 7] → -1.
*/

//! Count frequencies with a HashMap (element → count).
//! Single pass over the map entries maintaining maxFreq/maxEle and secondFreq/secondEle: a new champion demotes the old champion to second; anything between second and max becomes second.
//! Ties on the second slot break toward the smaller element. secondFreq == 0 at the end means no second frequency exists → -1. O(n) time, O(u) map space.

import java.util.HashMap;
import java.util.Map;

public class Freq_of_2nd_Most_Element {
    public static int getSecondMostFrequent(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }

        // Count frequencies of each element
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // TODO: Find the element with the second-highest frequency in an array
        int maxFreq = 0, secondFreq = 0;
        int maxEle = -1, secondEle = -1;

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            int ele = entry.getKey();
            int freq = entry.getValue();

            if (freq > maxFreq) {
                secondFreq = maxFreq;
                secondEle = maxEle;
                maxFreq = freq;
                maxEle = ele;
            } else if (freq > secondFreq) {
                secondFreq = freq;
                secondEle = ele;
            } else if (freq == secondFreq) {
                if (secondEle == -1 || ele < secondEle) {
                    secondEle = ele;
                }
            }
        }

        // If no second highest frequency exists (e.g., all elements have the same frequency)
        return secondFreq == 0 ? -1 : secondEle;
    }
}

// TEST: arr=[5,5,5,3,3,1] -> 3
// TEST: arr=[1,2,2,3,3,3] -> 2
// TEST: arr=[7,7,7,7] -> -1
