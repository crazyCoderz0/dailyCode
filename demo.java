import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class demo {

    public static void main(String[] args) {

        // System.out.println(isEven(10));
        int arr[] = {2, 4, 1, 3, 5};
        System.out.println(inversionCount(arr));
     //   System.out.println(Arrays.toString(arr));
    }

    static int inversionCount(int arr[]) {
        int cnt = 0;

        int tmpArr[] = new int[arr.length];

        for (int i = 0; i < arr.length - 1; i++) {
            int c;
            if (arr[i] > arr[i + 1]) {
                c = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = c;


                cnt++;

            }

        }

        System.out.println(Arrays.toString(arr));
        /*Given an array of integers arr[]. Find the Inversion Count in the array.
Two elements arr[i] and arr[j] form an inversion if arr[i] > arr[j] and i < j.

Inversion Count: For an array, inversion count indicates how far (or close) the array is from being sorted. If the array is already sorted then the inversion count is 0.
If an array is sorted in the reverse order then the inversion count is the maximum.

Examples:

1,2,4,3,5
1,2,3,4,5
Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The sequence 2, 4, 1, 3, 5 has three inversions (2, 1), (4, 1), (4, 3).
Input: arr[] = [2, 3, 4, 5, 6]
Output: 0
Explanation: As the sequence is already sorted so there is no inversion count.*/
        return cnt;
    }


    /*static boolean isPrime(int n) {
     *//*Given a number n, determine whether it is a prime number or not.

A prime number is a number greater than 1 that has no positive divisors other than 1 and itself.

Examples :

Input: n = 7
Output: true
Explanation: 7 has exactly two divisors: 1 and 7, making it a prime number.*//*
        boolean isPrime = false;
        for (int i = 1; i <= 5; i++) {
            if ((n % 2 != 0) || (n % 3 != 0) || (n % 5 != 0)) {
            }

        }
        return isPrime;

    }*/

    public static boolean isPrime(int n) {
        if (n <= 1) return false; // 0 and 1 are not prime
        if (n == 2) return true;  // 2 is the only even prime number
        if (n % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }


    public static int reverseDigits(int n) {
          /*You are given an integer n. Your task is to reverse the digits, ensuring that the reversed number has no leading zeroes.

Examples:

Input: n = 122
Output: 221
Explanation: By reversing the digits of number, number will change into 221.
Input : n = 200
Output: 2
Explanation: By reversing the digits of number, number will change into 2.*/
        String tmp = String.valueOf(n);

        char[] digits = tmp.toCharArray();
        StringBuilder s = new StringBuilder();
        for (int i = digits.length - 1; i >= 0; i--) {
            s.append(digits[i]);
        }
        return Integer.parseInt(String.valueOf(s));
    }


    static int sumOfDigits(int n) {
      /*Given a number n. Find the sum of all the digits of n.

Examples:

Input: n = 12
Output: 3
Explanation: Sum of 12's digits: 1 + 2 = 3*/
        String tmp = String.valueOf(n);

        char[] digits = tmp.toCharArray();
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum = sum + Integer.parseInt(String.valueOf(digits[i]));

        }

        return sum;
    }

    public static int nthTermOfAP(int a1, int a2, int n) {
    /*Given the first 2 terms a1 and a2 of an Arithmetic Series. Find the nth term of the series.

Examples:

Input: a1 = 2, a2 = 3, n = 4
Output: 5
Explanation: The series is: 2,3,4,5,6.... Thus, the 4th term is 5.
Input: a1 = 1, a2 = 3, n = 10
Output: 19
Explanation: The series is: 1,3,5,7,9,11,13,15,17,19,21.. Thus, the 10th term is 19.*/

//T =a+(n−1)×d


        int result = 0;
        int d = a2 - a1;
        result = a1 + (n - 1) * d;

        return result;

    }


/*
    static int oppositeFaceOfDice(int n) {
     */
/*You are given a cubic dice with 6 faces. All the individual faces have a number
     printed on them. The numbers are in the range of 1 to 6, like any ordinary dice.
     You will be provided with a face of this cube, your task is to guess the number on the opposite face of the cube.

Examples:

Input: n = 6
Output: 1
Explanation: For dice facing number 6 opposite face will have the number 1.
Input: n = 2
Output: 5
Explanation: For dice facing number 5 opposite face will have the number 2.*//*



        return 7-n;

    }
*/


/*
    static int closestNumber(int n, int m) {
        if (m == 0) {
            throw new IllegalArgumentException("Divisor m cannot be zero.");
        }

        int q = n / m;

        int lower = m * q;
        int higher = m * (n * m > 0 ? q + 1 : q - 1); // Direction depends on sign

        int distLow = Math.abs(n - lower);
        int distHigh = Math.abs(n - higher);

        if (distLow < distHigh) {
            return lower;
        } else if (distHigh < distLow) {
            return higher;
        } else {
            // Equal distance — choose one with greater absolute value
            return Math.abs(lower) >= Math.abs(higher) ? lower : higher;
        }
    }
*/
/*
    static int closestNumber(int n, int m) {
        // If m is 0, we can't divide by 0
        if (m == 0) {
            throw new IllegalArgumentException("Divisor m cannot be zero.");
        }

        // Find closest divisible value
        int q = n / m;
        int lower = m * q;        // Closest from below or exact
        int higher = m * (q + 1); // Closest from above

        int distLow = Math.abs(n - lower);
        int distHigh = Math.abs(n - higher);

        if (distLow < distHigh) {
            return lower;
        } else if (distHigh < distLow) {
            return higher;
        } else {
            // Same distance, return one with larger absolute value
            return (Math.abs(lower) >= Math.abs(higher)) ? lower : higher;
        }
    }
*/

    /* static int closestNumber(int n, int m) {
        //closest to n and divisible by m
        //-15, 6

        int closestNum = 0;
        for (int i = n; i >= 0; i--) {

            if (i % m == 0) {
                closestNum = i;
                break;
            }
        }

        return closestNum;
    }*/

    static List<Integer> get(int a, int b) {
        // code here
        int c;

        c = a;
        a = b;
        b = c;

        List<Integer> test = new ArrayList<>();
        test.add(a);
        test.add(b);
        return test;
    }

    public static int sumOfSquares(int number) {
        // code here
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            int sqr = (i * i);
            sum = sum + sqr;

        }
        return sum;
    }


    public static int seriesSum(int n) {
        // code here
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    static boolean isEven(int n) {

        return n % 2 == 0;

    }

    static ArrayList<Integer> getTable(int n) {
        // code here
        ArrayList<Integer> multiply = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {

            int res = i * n;
            multiply.add(res);
        }

        return multiply;
    }

}


