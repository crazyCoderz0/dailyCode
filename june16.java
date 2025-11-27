public class june16 {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 2, 3};

        System.out.println(countFreq(arr, 2));
    }

    public static int countFreq(int[] arr, int target) {
        // code here
/*Given a sorted array, arr[] and a number target, you need to find the number of occurrences of target in arr[].

Examples :

Input: arr[] = [1, 1, 2, 2, 2, 2, 3], target = 2
Output: 4
Explanation: target = 2 occurs 4 times in the given array so the output is 4.*/
        int cnt = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == target) {

                cnt++;

            }

        }
        return cnt;
    }
}
