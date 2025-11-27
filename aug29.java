import java.util.Arrays;

public class aug29 {
    public static void main(String[] args) {

        // int[] arr = {3, 2, 5, 4, 1, 1, 1, 2, 3, 6, 4, 3, 2, 55, 44, 33, 55, 55, 44};
      //  int[] arr = {3, 2, 0, 5, 0, 0, 22, 3, 3, 33, 0, 22, 1, 22, 4, 1,};
      //  replaceAllOcurrencesOf0(arr);

    }

    public static void replaceAllOcurrencesOf0(int[] arr) {

        int index = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {

            }

        }

    }

    public static void getSecondSmallest(int[] arr) {
        int res = Integer.MIN_VALUE;
        Arrays.sort(arr);
        int arrSize = arr.length - 1;

        for (int i = 0; i <= arrSize; i++) {
            if (arr[i] != arr[i + 1]) {
                res = arr[i + 1];
                break;
            }
        }

        System.out.printf(String.valueOf(res));

    }

    public static void getSecondLargest(int[] arr) {

        int res = Integer.MIN_VALUE;
        Arrays.sort(arr);
        int arrSize = arr.length - 1;
        if (arrSize > 2) {
            for (int i = arrSize; i >= 0; i--) {
                if (arr[i] != arr[i - 1]) {
                    res = arr[i - 1];
                    break;
                }

            }
            System.out.printf(String.valueOf(res));
        }
    }

}
