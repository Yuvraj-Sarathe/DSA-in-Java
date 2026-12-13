import java.util.Arrays;

public class Union {
    public int[] unionArray(int[] nums1, int[] nums2) {
        int i=0, j=0, k=0;
        int n = nums1.length;
        int m = nums2.length;
        int[] arr = new int[n+m];
        
        while(i<n && j<m){
            int candidate;

            if (nums1[i] < nums2[j]) {
                candidate = nums1[i++];
            } else if (nums2[j] < nums1[i]) {
                candidate = nums2[j++];
            } else { // equal
                candidate = nums1[i++];
                j++;
            }

            if (k == 0 || candidate != arr[k - 1]) {
                arr[k++] = candidate;
            }

        }

        while(i<n){
            if(k==0 || nums1[i] != arr[k-1]){
                arr[k++] = nums1[i];
            }
            i++;
        }

        while(j<m){
            if(k==0 || nums2[j] != arr[k-1]){
                arr[k++] = nums2[j];
            }
            j++;
        }

        return Arrays.copyOf(arr, k);
    }
}
