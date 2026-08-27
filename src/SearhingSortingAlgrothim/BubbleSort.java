package SearchingSortingAlgorithm;

public class BubbleSort {
    static int[] b_s(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = 0; j < arr.length - i - 1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {10, 11, 1, 7, 9, 13};
        int[] sorted = b_s(arr);

        System.out.println("Sorted array:");
        for(int i = 0; i < sorted.length; i++){
            System.out.print(" "+sorted[i]);
        }
    }
}
