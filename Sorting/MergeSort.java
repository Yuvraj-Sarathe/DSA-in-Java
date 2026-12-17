//! Recursive split at the overflow-safe midpoint (left + ((right-left) >>> 1)).
//! Small win: skip the merge entirely when arr[mid] <= arr[mid+1] — the halves are already in order.
//! Merge uses ONE pre-allocated aux array + System.arraycopy (no per-call allocation), copying back with the standard two-way walk. O(n log n) time, O(n) auxiliary.

import java.util.Arrays;

/*
! Divide and Merge
* Divide an array into 2 sub parts and continue doing that until reached a single element (sorted in itself)
* Merge 2 sorted sub arrays into a single sorted array
*/
public class MergeSort {

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int[] aux = new int[arr.length]; // Allocated once here
        sort(arr, aux, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int[] aux, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + ((right - left) >>> 1);

        sort(arr, aux, left, mid);
        sort(arr, aux, mid + 1, right);

        if (arr[mid] <= arr[mid + 1]) {
            return;
        }

        merge(arr, aux, left, mid, right);
    }

    private static void merge(int[] arr, int[] aux, int left, int mid, int right) {
        int size = right - left + 1;

        //* (sourceArray, sourceStartPos, destArray, destStartPos, numberOfElementsToCopy)
        System.arraycopy(arr, left, aux, 0, size);

        int i = 0;
        int j = mid - left + 1;

        for (int k = left; k <= right; k++) {
            if (j >= size || (i <= mid - left && aux[i] <= aux[j])) {
                arr[k] = aux[i++];
            } else {
                arr[k] = aux[j++];
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = { 45, 98, 5, 22, 1, 65, 87, 3, 21, 24 };
        System.out.println("Before: " + Arrays.toString(arr));

        sort(arr);

        System.out.println("After:  " + Arrays.toString(arr));
    }
}

// TEST:  -> Before: [45, 98, 5, 22, 1, 65, 87, 3, 21, 24]\nAfter:  [1, 3, 5, 21, 22, 24, 45, 65, 87, 98]
