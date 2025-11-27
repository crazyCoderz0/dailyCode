import java.math.BigInteger;
import java.util.Arrays;
import java.util.Locale;

public class june {
    public static void main(String[] args) {

        // System.out.println(multiplyStrings("342857466747623190253535915582654079729535249666495366204751947309612861759399743340838318159436477709808", "342857466747623190253535915582654079729535249666495366204751947309612861759399743340838318159436477709808"));
        System.out.println(editDistance("geek", "gesek"));
    }

    public static int editDistance(String s1, String s2) {
        // Code here
        /*Input: s1 = "geek", s2 = "gesek"
Output: 1
Explanation: One operation is required, inserting 's' between two 'e' in s1.*/

        /*Insert a character at any position of the string.
Remove any character from the string.
Replace any character from the string with any other character.*/

        char[] tmpArr1 = s1.toCharArray();
        char[] tmpArr2 = s2.toCharArray();
        int cont = 0;
        int k = 0;
        if (s1.equals(s2)) {
            cont = 0;
        } else {

            for (int i = 0; i < tmpArr2.length - 1; i++) {

                if (tmpArr2[i] != tmpArr1[i]) {
                    cont++;
                    tmpArr1[i]  = tmpArr2[i];
                    i--;
                   // continue;
                }

                /*else {

                    break;

                }*/
                /*for (int j = 0; j < tmpArr1.length - 1; j++) {

                    if (tmpArr2[i] != tmpArr1[j]) {
                        cont++;
                        continue;
                    } else {
                        break;

                    }

                }*/
            }
        }
        return cont;
    }


    public static String multiplyStrings(String s1, String s2) {
        // code here.
        /*Input: s1 = "0033", s2 = "2"
Output: "66"
Explanation: 33 * 2 = 66 */
        BigInteger first = new BigInteger(s1);
        BigInteger second = new BigInteger(s2);

        String res = "";

        if ((first.equals(0)) || (second.equals(0))) {
            res = "0";
        } else {
            res = String.valueOf(first.multiply(second));
        }


        return res;
    }

    public static String reverseWords(String s) {
        // Code here
        //"much very program this like i"
        /*StringBuilder reversedStr = new StringBuilder(s);
        String tmp=  reversedStr.reverse().toString().trim() ;
*/

        /*For Input :
"cb ipctpyru  bovcbo"
Your Code's output is:
"bovcbo  ipctpyru cb"
It's Correct output is:
"bovcbo ipctpyru cb"
Output Difference:
""bovcbo   ipctpyru cb""*/

        String[] tmpArr = s.trim().split("\\s");
        StringBuilder tmp = new StringBuilder();

        for (int i = tmpArr.length - 1; i >= 0; i--) {
            if (i == 0) {
                tmp.append(tmpArr[i].trim());
            } else if (tmpArr[i].isBlank()) {

            } else {
                tmp.append(tmpArr[i].trim() + " ");
            }
        }

        // System.out.println(tmp);


        return tmp.toString();
    }

   /* public static String reverseString(String s) {
        StringBuilder reversedStr = new StringBuilder(s);
      String tmp=  reversedStr.reverse().toString() ;

        return tmp;
    }*/

/*
        public static String reverseString(String s) {
        */
/*You are given a string s, and your task is to reverse the string.

Examples:

Input: s = "Geeks"
Output: "skeeG"*//*

        String reversedStr = "";

        char[] tmpArr = s.toCharArray();
        char[] tmpArrRev = s.toCharArray();
        StringBuilder tmpStr = new StringBuilder("");
        int k = tmpArr.length - 1;
        int cnt = 0;
        for (int i = k; i >= 0; i--) {

            tmpArrRev[cnt] = tmpArr[i];
            tmpStr.append(tmpArr[i]);
            cnt++;
        }

       // System.out.println(tmpStr);
        reversedStr = tmpStr.toString();
        return reversedStr;
    }
*/
}
