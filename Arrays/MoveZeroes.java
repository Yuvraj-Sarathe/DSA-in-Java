public class MoveZeroes {
    /*
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int count = 0;
        if (n <= 1) return;
        
        for (int i = 0; i < n - count; i++) {
            if (nums[i] == 0) {
                count++;
                for (int j = i; j < n - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                nums[n - count] = 0;
                i--;
            }   
        }
    }
    */

    public void moveZeroes(int[] nums) {
        if(nums.length==1) return;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                count++;
            } else if (count > 0) {
                swap(nums, i, i - count);
            }
        }
    }

    private void swap(int[] arr, int l, int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

}
