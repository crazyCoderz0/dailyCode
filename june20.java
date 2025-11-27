import java.util.ArrayList;
import java.util.Scanner;

public class june20 {
    public static void main(String[] args) {
        // float a = 5.43F;
        // float b = 2.653F;
        //  System.out.println(divisionWithPrecision(a,b));
        //printIndividualLine();

     //   utility(new Scanner())
    }

    public static void utility(Scanner scn) {
        // code here
        String a = scn.nextLine().trim();
        String b = scn.nextLine().trim();
        System.out.println(a + " " + b);
    }

    public static void fizzBuzz(int number) {
        // Write your code here.
        /*If the number is divisible by 3, you print "Fizz" (without quotes)
If the number is divisible by 5, you print "Buzz" (without quotes)
If the number is divisible by both 3 and 5, you print "FizzBuzz"*/
        if ((number % 3 == 0) && (number % 5 == 0)) {
            System.out.println("FizzBuzz");
        } else if (number % 3 == 0) {
            System.out.println("Fizz");
        } else if (number % 5 == 0) {
            System.out.println("Buzz");
        }
    }


    static void printIndividualLine() {

        // Your code here
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.nextLine());

    }

    static String revStr(String s) {
        // code here
        StringBuilder tmp = new StringBuilder(s);
        return tmp.reverse().toString();
    }

    static String toLower(String s) {
        // code here
        return s.toLowerCase();
    }

    static ArrayList<Float> divisionWithPrecision(float a, float b) {
        // code here
        ArrayList<Float> tmp = new ArrayList<>();
        Float div = a / b;
        String divFormatted = String.format("%.3f", div);
        tmp.add(div);

        //  [2.0467393, 2.047]
        tmp.add(Float.valueOf(divFormatted));
        return tmp;
    }

    public static String compareNM(int n, int m) {
        // code here
        /*Return "lesser" if n < m,  "equal" if n == m, and "greater" if n > m.*/
        if (n < m) {
            return "lesser";
        } else if (n == m) {
            return "equal";
        } else {
            return "greater";
        }
    }
}
