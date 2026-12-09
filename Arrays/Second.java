public class Second {
    public static void secondlargest(int[] arr){
        int max = arr[0];
        int sec = arr[1];
        int maxIdx = 0;
        int Idx = 1;
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>max){
                sec = max;
                max = arr[i];
                Idx = maxIdx;
                maxIdx = i;
            }else if(arr[i]<max && arr[i]>sec){
                sec = arr[i];
                Idx = i;
            }
        }
        System.out.println("Second largest element at index:" + Idx + " with the value of:" + sec);
    }

    public static void main(String[] args) {
        int arr[] = {111, 5, 6, 9, 16, 24, 35, 47, 56, 67, 88, 89, 90, 95, 100};
        secondlargest(arr);
    }
}
