public class FliptoMaximize1s {


    public static void main(String[] args) {
      int  arr[] = {1, 0, 0, 1, 0};
        System.out.println("Flip to Maximize 1s :-> " +maxOnes(arr));


    }


    //Given an array arr[] consisting of 0’s and 1’s. A flip operation involves changing all 0's to 1's and all 1's to 0's within a contiguous subarray. Formally, select a range (l, r) in the array arr[], such that (0 ≤ l ≤ r < n) holds and flip the elements in this range.
    //
    //Return the maximum number of 1's you can get in the array after doing at most 1 flip operation.
    //
    //Examples :
    //
    //Input: arr[] = [1, 0, 0, 1, 0]
    //Output: 4
    //Explanation: By flipping the subarray from index 1 to 2, the array becomes [1, 1, 1, 1, 0]. This results in a total of 4 ones, which is the maximum possible after at most one flip.
    //Input: arr[] = [1, 0, 0, 1, 0, 0, 1]
    //Output: 6
    //Explanation: By flipping the subarray from index 1 to 5, the array becomes [1, 1, 1, 0, 1, 1, 1]. This results in a total of 6 ones, which is the maximum possible after at most one flip


    public static int maxOnes(int arr[]) {
        int totalOnes = 0;

        for (int num : arr) {
            if (num == 1) {
                totalOnes++;
            }
        }

        int maxGain = 0;
        int currentGain = 0;

        for (int num : arr) {
            int value = (num == 0) ? 1 : -1;

            currentGain = Math.max(value, currentGain + value);
            maxGain = Math.max(maxGain, currentGain);
        }

        return totalOnes + maxGain;
    }



}
