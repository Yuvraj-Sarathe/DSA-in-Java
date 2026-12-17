import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class QuickSort {

    /*
     * Public entry point for sorting an array in ascending order.
    */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int partitionIndex = partition(arr, low, high);
            quickSort(arr, low, partitionIndex - 1);
            quickSort(arr, partitionIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        // Pick a random pivot and move it to the start to prevent O(n^2) on sorted arrays
        int randomPivotIndex = ThreadLocalRandom.current().nextInt(low, high + 1);
        swap(arr, low, randomPivotIndex);

        int pivot = arr[low];
        int i = low;
        int j = high;

        while (i < j) {
            while (i <= high && arr[i] <= pivot) {
                i++;
            }
            // j will naturally stop at 'low' since arr[low] == pivot, no extra bounds check needed
            while (arr[j] > pivot) {
                j--;
            }
            if (i < j) {
                swap(arr, i, j);
            }
        }

        // Place pivot in its final sorted position
        swap(arr, low, j);
        return j;
    }

    private static void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    public static void main(String[] args) {
        int[] numbers = { 64, 34, 25, 12, 22, 11, 90 };
        System.out.println("Before sorting: " + Arrays.toString(numbers));

        sort(numbers);

        System.out.println("After sorting:  " + Arrays.toString(numbers));
    }
}
