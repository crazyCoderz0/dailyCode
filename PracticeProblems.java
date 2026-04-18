import java.util.ArrayList;

public class PracticeProblems {

    public static void main(String[] args) {
        System.out.println(nSum(5));


        System.out.println(getTable(5));


        System.out.println(greatestOfThree(66, 66, -5));

        System.out.println(calculate(10, 4, 7, 9));
    }

    /*Given an integer n find the sum of the first n natural number.

Example :

Input: n = 10
Output: 55
Explanation: 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9 + 10 = 55.
*/
    public static int nSum(int n) {
        // code here

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            ans += i;
        }

        return ans;
    }

/*Create the multiplication table from 1 to 10 for a given number n and return the table as an array.

Examples:

Input: n = 9
Output: 9 18 27 36 45 54 63 72 81 90*/

    static ArrayList<Integer> getTable(int n) {
        // code here

        ArrayList<Integer> res = new ArrayList<Integer>();

        int mul = 0;
        for (int i = 1; i <= 10; i++) {
            mul = n * i;
            res.add(mul);
        }
        return res;

    }

    /*Given 3 numbers a, b and c. Find the greatest number among them.

Examples:

Input: a = 10, b = 3, c = 2
Output: 10
Explanation: 10 is greatest among the three */

    public static int greatestOfThree(int a, int b, int c) {
        // code here

        if ((a >= b) & (a >= c)) {
            return a;
        } else if ((b >= a) & (b >= c)) {
            return b;
        } else {
            return c;
        }

    }


    /*Given four inputs that are stored in variables a, b, c, and d. You need to write an expression to evaluate the following formula. Use integer division. The expression should be a single statement.



Examples:

Input: a = 10, b = 4, c = 7, d = 9
Output: 11
Explanation: 10 + 4 = 14, 14 // 7 = 2(Python) or 14 / 7 = 2(Java or CPP or C), 2 + 9 = 11.*/

    //  -->  (a+b)/c  +d
    public static int calculate(int a, int b, int c, int d) {
        // code here

        int sum = ((a + b)/c) + d;
        return sum;

    }


}
