import java.util.ArrayList;
import java.util.List;

public class SortedIntersection {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> resultList = new ArrayList<>();
        int i = 0; // Pointer for nums1
        int j = 0; // Pointer for nums2

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] == nums2[j]) {
                resultList.add(nums1[i]);
                i++;
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }

        int[] arr = new int[resultList.size()];
        for (int k = 0; k < resultList.size(); k++) {
            arr[k] = resultList.get(k);
        }
        return arr;
    }
}
