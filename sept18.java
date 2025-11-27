import java.util.ArrayList;
import java.util.Arrays;

public class sept18 {
    public static void main(String[] args) {
        int arr[] = {7, 10, 4, 3, 20, 15};

        // missingNum(arr);
      //  System.out.println(findDuplicates(arr));
        //System.out.println(kthSmallest(arr , 3));
    }

    /*public static int kthSmallest(int[] arr, int k) {
        //int arr[] = {7, 10, 4, 3, 20, 15};
//Arrays.binarySearch()

        for (int i = 0; i <arr.length ; i++) {

        }


    }*/

    public static ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> tmpArr = new ArrayList<>();
        Arrays.sort(arr);
        int cnt = 0;
        int tmp = 0;
        for (int i = 1; i <= arr.length; i++) {

            if (tmpArr.contains(arr[i - 1])) {
                continue;
            } else {

                if (tmp != arr[i - 1]){
                    cnt=0;
                }

                tmp = arr[i - 1]; //1
                cnt++;


            }

            if (cnt > 1) {
                tmpArr.add(tmp);
                cnt = 0;
            }

        }
        return tmpArr;
    }

    public static int missingNum(int arr[]) {
        // code here
        int res = -1;
        Arrays.sort(arr);

        for (int i = 1; i <= arr.length; i++) {

            if (arr[i - 1] != i) {
                res = i;
                break;
            }

        }

        if (res == -1) {
            res = arr.length + 1;
        }

        return res;

        //  System.out.printf(String.valueOf(res));
    }
}
