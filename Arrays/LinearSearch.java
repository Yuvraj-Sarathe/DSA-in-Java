public class LinearSearch{
    public static int Search(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target) return i;
        }
        return -1;
    }

    public static void main(String[] args){
        int arr[] = {2, 5, 6, 7, 44, 23, 64, 75, 22};
        int idx = Search(arr, 2);
        if(idx==-1) System.out.println("Not found!");
        else System.out.println("At position:"+(idx+1));
    }
}