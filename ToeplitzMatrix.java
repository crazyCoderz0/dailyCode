public class ToeplitzMatrix {

    /*
     * Problem:
     * A Toeplitz matrix is a matrix where every diagonal (top-left to bottom-right)
     * has the same elements.
     *
     * Example:
     * 1  2  3  4
     * 5  1  2  3
     * 6  5  1  2
     *
     * All diagonals have same values → valid Toeplitz matrix.
     *
     * Task:
     * Return true if the given matrix is Toeplitz, otherwise false.
     */

    /*
     * Approach / Trick:
     * Instead of checking full diagonals, compare each element with its
     * top-left neighbor.
     *
     * Condition:
     * mat[i][j] == mat[i-1][j-1]
     *
     * Start from i=1 and j=1 because first row and first column
     * don’t have top-left elements.
     *
     * If any mismatch → return false
     * If all match → return true
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(1)
     */

    public boolean isToeplitz(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                // Compare with top-left diagonal element
                if (mat[i][j] != mat[i - 1][j - 1]) {
                    return false; // Not Toeplitz
                }
            }
        }
        return true; // All diagonals are consistent
    }

    /*
     * Dry Run Example:
     *
     * Matrix:
     * 1  2  3
     * 4  1  2
     * 5  4  1
     *
     * Steps:
     * (1,1): 1 == 1 ✔
     * (1,2): 2 == 2 ✔
     * (2,1): 4 == 4 ✔
     * (2,2): 1 == 1 ✔
     *
     * Result → true
     */

    // Optional: main method for testing
    public static void main(String[] args) {
        ToeplitzMatrix obj = new ToeplitzMatrix();

        int[][] mat = {
                {1, 2, 3, 4},
                {5, 1, 2, 3},
                {6, 5, 1, 2}
        };

        System.out.println(obj.isToeplitz(mat)); // Output: true
    }
}