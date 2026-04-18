public class KadaneAlgo {

    public static void main(String[] args) {

        int arr[] = {1, 0, 0, 1, 0};

        System.out.println("Kadane's Res :->  " + kadaneAlgo(arr));

    }

    // Kadane's Algo

    public static int kadaneAlgo(int[] arr) {
        int totalOnes = 0;
        for (int x : arr) {
            if (x == 1) totalOnes++;
        }

        int currentGain = 0;
        int maxGain = Integer.MIN_VALUE;

        int tempStart = 0;
        int start = -1, end = -1;

        for (int i = 0; i < arr.length; i++) {
            int value = (arr[i] == 0) ? 1 : -1;

            if (value > currentGain + value) {
                currentGain = value;
                tempStart = i;
            } else {
                currentGain += value;
            }

            if (currentGain > maxGain) {
                maxGain = currentGain;
                start = tempStart;
                end = i;
            }
        }

        maxGain = Math.max(0, maxGain);

        return totalOnes + maxGain;
    }
}
