import java.util.HashSet;

public class AnagramPalindrome {
/*Given a string s, determine whether its characters can be rearranged to
form a palindrome. Return true if it is possible to rearrange the string into a palindrome; otherwise, return false.

Examples

Input: s = "baba"
Output: true
Explanation: Can be rearranged to form a palindrome "abba"
*/

    public static void main(String[] args) {
        System.out.println(canFormPalindrome("baba"));
    }

   static boolean canFormPalindrome(String s) {
        HashSet<Character> set = new HashSet<>();

        for (char ch : s.toCharArray()) {
            if (set.contains(ch)) {
                set.remove(ch);
            } else {
                set.add(ch);
            }
        }

        return set.size() <= 1;
    }
}
