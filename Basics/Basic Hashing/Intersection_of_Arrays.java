//TODO: Return the unique intersection of two integer arrays - LeetCode 349
// Time: O(n + m) - build set1, probe with set2
// Space: O(n + m) - two HashSets
// SOLVE: int[] intersection(int[] nums1, int[] nums2)

/*
import java.util.HashMap;
! Given two integer arrays nums1 and nums2, return an array of their intersection.
! Each element in the result must be unique and you may return the result in any order.
*/

//! Set1 holds every distinct value of nums1 (dedup for free).
//! Walk nums2: any value already in set1 goes into set2 — set2 stays unique because it's a set, so no result-dedup pass is needed.
//! Copy set2 into an int[] and return. O(n + m) time, O(n + m) space. (Follow-up to try: O(n) space with one set + in-place compaction.)

import java.util.HashSet;
import java.util.Set;

public class Intersection_of_Arrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int x : nums1) set1.add(x);
        for (int y : nums2) {
            if (set1.contains(y)) set2.add(y);
        }

        int[] intersection = new int[set2.size()];
        int i = 0;
        for (int x : set2) intersection[i++] = x;
        return intersection;
    }
}

// TEST: nums1=[1,2,2,1], nums2=[2,2] -> [2]
// TEST: nums1=[4,9,5], nums2=[9,4,9,8,4] -> [9,4]
