//TODO: Print the frequency of each distinct element of an array (HashMap counting)
// Time: O(n) - single pass with merge()
// Space: O(u) - HashMap of unique elements

//! Problem Statement: Given an array, we have found the number of occurrences of each element in the array.

/*
! Given an array, find the number of occurrences of each distinct element — return them as a map of element → frequency.
*/

/*
! Example: [1, 2, 2, 3, 3, 3] → {1: 1, 2: 2, 3: 3}. This is the counting-hashing reference demo (prints/returns the full frequency table).
*/

import java.util.*;

public class Frequency_of_each_element_in_the_array {
    public Map<Integer, Integer> getFrequencies(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int num : arr) {
            map.merge(num, 1, Integer::sum);
        }
        
        return map;
    }
}