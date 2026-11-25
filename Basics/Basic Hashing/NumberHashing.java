//TODO: Build a frequency array (index = value) for integers bounded in [0,12]
// Time: O(n) - single pass
// Space: O(13) - fixed-size counter array

// This method counts the occurrences of integers (bounded between 0 and 12) in the input array and returns their frequencies mapped by index.
// SOLVE: int[] hashArray(int[] arr)

/*
! Given an array of integers where every value is bounded in [0, 12], build its frequency table: a 13-slot array where hash[v] equals how many times value v appears.
*/

/*
! Example: [1, 2, 2, 3] → [0, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0] (slot 0 has 0, slot 1 has one 1, slot 2 has two 2s, slot 3 has one 3).
*/

//! The value IS the index — no map needed when the range is small and known: hash[arr[i]] += 1 in one pass.
//! Return the whole 13-slot array; queries are then free lookups.
//! O(n) time, O(13) = O(1) space. This is the number version of the character-hashing pattern.


public class NumberHashing{
    public int[] hashArray(int[] arr) {
        int[] hash = new int[13];
        for(int i=0; i<arr.length; i++){
            hash[arr[i]] += 1;
        }
        return hash;
    }
}

// TEST: arr=[1,2,2,3] -> [0,1,2,1,0,0,0,0,0,0,0,0,0]
