public class BinarySearch {
    public static int BinarySearch(int arr[], int target){
        int left = 0;
        int right = arr.length-1;

        while(left<=right){
            int mid = left + (right-left)/2;
            if(arr[mid]==target) return mid;
            else if(arr[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {1, 5, 6, 9, 16, 24, 35, 47, 56, 67, 88, 89, 90, 95, 100};
        int idx = BinarySearch(arr, 56);
        if(idx==-1) System.out.println("Not found!");
        else System.out.println("At position:"+(idx+1));
    }
}
