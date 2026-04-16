public class RemoveSpaces {

    public static void main(String[] args) {
        System.out.println(removeSpaces("gfg test ing  ogg"));
    }

    static String removeSpaces(String s) {

        char[] arr = s.toCharArray();
        String tmpRes = "";


        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != ' ') {
                tmpRes += arr[i];
            }

        }
        return tmpRes;
    }
}

