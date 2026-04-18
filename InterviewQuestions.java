public class InterviewQuestions {

    public static void main(String[] args) {

        System.out.println(sumOfSeries(5));
    }

    // Interview question Jivo Care
    // Want to print sum of series 1+1/2+1/3+1/4 ....1/n
    // we will pass n here and get sum in return

    static double sumOfSeries(int n) {

        double res = 0.0;

        for (int i = 1; i <= n; i++) {

            res += (double) 1 /i;

        }

        return res;

    }

}
