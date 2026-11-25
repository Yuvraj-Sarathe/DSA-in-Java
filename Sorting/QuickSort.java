import java.util.*;

public class QuickSort {
    public static void sort(int[] arr, int low, int high) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        if (low < high) {
            int partitionIndex = quick(arr, low, high);
            sort(arr, low, partitionIndex - 1);
            sort(arr, partitionIndex + 1, high);
        }
    }

    private static int quick(int[] arr, int low, int high) {
        int pivot = arr[low]; // Pivot value
        int i = low;
        int j = high;

        while (i < j) {
            // Bounds check MUST come first; increment i while elements <= pivot
            while (i <= high && arr[i] <= pivot) {
                i++;
            }
            // Decrement j while elements > pivot
            while (j >= low && arr[j] > pivot) {
                j--;
            }
            if (i < j) {
                swap(arr, i, j);
            }
        }
        
        // Place the pivot in its correct sorted position
        swap(arr, low, j);
        return j; // Return the partition index
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] numbers = { 64, 34, 25, 12, 22, 11, 90 };
        System.out.println("Before sorting: " + Arrays.toString(numbers));
        
        // Pass numbers.length - 1 as the high index
        sort(numbers, 0, numbers.length - 1);
        
        System.out.println("After sorting: " + Arrays.toString(numbers));
    }
}
