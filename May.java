public class May {
    public static void main(String[] args) {
        System.out.println(isPalindrome2("123321"));
    }

    public static boolean isPalindrome2(String str) {
        String tmp = str.toLowerCase();
        StringBuilder builder = new StringBuilder(tmp);

        return tmp.contentEquals(builder.reverse());
    }

    public static boolean isPalindrome(String str) {
        // Remove non-alphanumeric characters and convert to lowercase
        // str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        str = str.toLowerCase();
        char[] charArray = str.toCharArray();
        int left = 0, right = charArray.length - 1;

        while (left < right) {
            if (charArray[left] != charArray[right]) {
                return false;  // Not a palindrome
            }
            left++;
            right--;
        }

        return true;  // It's a palindrome
    }

    public static boolean isPalindrome1(String str) {
        int left = 0, right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }



}
