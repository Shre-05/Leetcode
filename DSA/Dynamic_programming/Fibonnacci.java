
public class Fibonnacci {

    public static void main(String[] args) {

        FibonnacciSolution f = new FibonnacciSolution();

        System.out.println("Recursion: " + f.usingRecusrion(5));
        System.out.println("Memoization: " + f.usingMemoization(5));
        System.out.println("Tabulation: " + f.usingTabulation(5));
        System.out.println("Space Optimization: " + f.usingSpaceOptimizaton(5));
    }
}

class FibonnacciSolution {

    /*
     * 1. RECURSION
     *
     * TC: O(2^n) approximately
     * SC: O(n) - recursive call stack
     *
     * HOW IT WORKS:
     * - Calls itself for n-1 and n-2.
     * - Keeps breaking the problem into smaller subproblems.
     * - Recalculates the same Fibonacci values multiple times.
     *
     * PROBLEM:
     * - Overlapping subproblems cause repeated calculations.
     */

    public int usingRecusrion(int n) {

        // Base condition
        if (n <= 1) {
            return n;
        }

        return usingRecusrion(n - 1) + usingRecusrion(n - 2);
    }


    /*
     * 2. MEMOIZATION (TOP-DOWN DP)
     *
     * TC: O(n)
     * SC: O(n) - DP array + recursive call stack
     *
     * HOW IT WORKS:
     * - Uses recursion along with a DP array.
     * - Stores already calculated answers.
     * - If an answer is already available, reuses it.
     * - Avoids repeated calculations.
     *
     * IMPORTANT:
     * - DP array must be created only once.
     * - Therefore, we use a helper method.
     */

    public int usingMemoization(int n) {

        if (n <= 1) {
            return n;
        }

        int dpArray[] = new int[n + 1];

        // Initialize all positions with -1.
        // -1 means the value has not been calculated yet.
        for (int i = 0; i <= n; i++) {
            dpArray[i] = -1;
        }

        return memoizationHelper(n, dpArray);
    }

    private int memoizationHelper(int n, int[] dpArray) {

        // Base condition
        if (n <= 1) {
            return n;
        }

        // If already calculated, return stored value.
        if (dpArray[n] != -1) {
            return dpArray[n];
        }

        // Calculate, store and return the result.
        dpArray[n] = memoizationHelper(n - 1, dpArray)
                   + memoizationHelper(n - 2, dpArray);

        return dpArray[n];
    }


    /*
     * 3. TABULATION (BOTTOM-UP DP)
     *
     * TC: O(n)
     * SC: O(n) - DP array
     *
     * HOW IT WORKS:
     * - Starts from the known base cases.
     * - Calculates answers iteratively.
     * - Builds the solution from smaller subproblems.
     * - Does not use recursion.
     */

    public int usingTabulation(int n) {

        if (n <= 1) {
            return n;
        }

        int dpArray[] = new int[n + 1];

        // Base cases
        dpArray[0] = 0;
        dpArray[1] = 1;

        // Build the DP array from 2 to n.
        for (int i = 2; i <= n; i++) {
            dpArray[i] = dpArray[i - 1] + dpArray[i - 2];
        }

        return dpArray[n];
    }


    /*
     * 4. SPACE OPTIMIZATION
     *
     * TC: O(n)
     * SC: O(1)
     *
     * HOW IT WORKS:
     * - Fibonacci only needs the previous two values.
     * - Instead of storing the entire DP array,
     *   we maintain only two variables.
     * - Reduces auxiliary space from O(n) to O(1).
     */

    public int usingSpaceOptimizaton(int n) {

        if (n <= 1) {
            return n;
        }

        int prev2 = 0;
        int prev = 1;

        for (int i = 2; i <= n; i++) {

            int curri = prev + prev2;

            prev2 = prev;
            prev = curri;
        }

        return prev;
    }
}
