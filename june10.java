import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class june10 {
    public static void main(String[] args) {
        // System.out.println(isPalindrome("geeg"));

        int[] myArr = {1, 2, 3, 4, 5, 6, 7, 8,8};

        System.out.println(secondLargest(myArr));
    }

    public static int secondLargest(int[] arr) {

        Arrays.sort(arr);
        int res = 0;
        for (int i = arr.length - 1; i > 0; i--) {
            if (arr[i] > arr[i - 1]) {
                res = arr[i - 1];
                break;
            }


        }

        return res;

    }

    public static boolean isPalindrome(String s1) {
        char[] tmpArr = s1.toCharArray();
        int n = tmpArr.length - 1;
        boolean isPalindrome = true;
        int cnt = tmpArr.length - 1;
        for (int i = 0; i < n; i++) {

            if (tmpArr[i] != tmpArr[cnt]) {
                isPalindrome = false;
                break;
            }
            cnt--;
        }

        return isPalindrome;
    }


/*
   public static int countStrings(String s) {
        // code here
*/
/*Given a string s, return the number of distinct strings that can be obtained by exactly one swap of two different indices (i < j).

Examples:

Input: s = "geek"
Output: 6
Explanation: After one swap, There are only 6 distinct strings possible.(i.e "egek","eegk","geek","geke","gkee" and "keeg")
Input: s = "aaaa"
Output: 1
Explanation: Only one distinct string is possible after one swap(i.e "aaaa")
*//*

       Set<String> distinct = new HashSet<>();
       char[] myArr = s.toCharArray();
       int n = myArr.length;

       for (int i = 0; i < n; i++) {


       }

    }
*/
}
