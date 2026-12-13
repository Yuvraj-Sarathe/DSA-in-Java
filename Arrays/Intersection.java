import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Intersection {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums1) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> resultList = new ArrayList<>();
        for (int num : nums2) {
            if (countMap.getOrDefault(num, 0) > 0) {
                resultList.add(num);
                countMap.put(num, countMap.get(num) - 1);
            }
        }

        int[] arr = new int[resultList.size()];
        int k = 0;
        for (int num : resultList) {
            arr[k++] = num;
        }
        return arr;
    }
}
