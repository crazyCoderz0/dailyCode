public class Atoi {
    public static void main(String[] args) {
        String s = " 1231231231311133";


        System.out.println(myAtoi(s));
    }


    public static int myAtoi(String s) {
        // code here


            int i = 0, n = s.length();

            // 1. Skip leading whitespaces
            while (i < n && s.charAt(i) == ' ') {
                i++;
            }

            // 2. Handle sign
            int sign = 1;
            if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
                sign = (s.charAt(i) == '-') ? -1 : 1;
                i++;
            }

            // 3. Convert digits
            int result = 0;

            while (i < n && Character.isDigit(s.charAt(i))) {
                int digit = s.charAt(i) - '0';

                // 4. Handle overflow BEFORE multiplying
                if (result > (Integer.MAX_VALUE - digit) / 10) {
                    return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }

                result = result * 10 + digit;
                i++;
            }

            return result * sign;
        }

    }

