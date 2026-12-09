//TODO: Given a binary numsay nums, return the maximum number of consecutive 1's in the numsay.
//! LEETCODE 485
/*
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
*/

public class Consecutive {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current = 0;
        int best = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==1 && best<=current){
                current++;
                best++;
            }
            else if(nums[i]==1) current++;
            if(nums[i]==0){
                current = 0;
            }
        }
        if(current>best) best = current;
        return best;
    }
}
