public class LargestElement {
    public static void largest(int[] arr){
        int max = arr[0];
        int maxIdx = 0;
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
                maxIdx = i;
            }    
        }
        System.out.println("Largest element at index:" + maxIdx + " with the value of:" + max);
    }

    public static void main(String[] args) {
        int arr[] = {1, 5, 6, 9, 16, 24, 35, 47, 56, 67, 88, 89, 90, 95, 100};
        largest(arr);
    }
}
