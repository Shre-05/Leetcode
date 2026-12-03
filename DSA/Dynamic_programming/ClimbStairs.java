/*
70. Climbing Stairs
Solved
Easy
Topics
premium lock icon
Companies
Hint
You are climbing a staircase. It takes n steps to reach the top.

Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

 

Example 1:

Input: n = 2
Output: 2
Explanation: There are two ways to climb to the top.
1. 1 step + 1 step
2. 2 steps
Example 2:

Input: n = 3
Output: 3
Explanation: There are three ways to climb to the top.
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step
 

Constraints:

1 <= n <= 45
 
 */
import java.util.*;

import java.util.*;

public class ClimbStairs {

    public static void main(String[] args) {

        ClimbingStairsSolution c = new ClimbingStairsSolution();

        int n = 5;

        System.out.println("Recursion: " + c.usingRecusrion(n));
        System.out.println("Memoization: " + c.usingMemoization(n));
        System.out.println("Tabulation: " + c.usingTabulation(n));
        System.out.println("Space Optimization: " + c.usingSpaceOptimizaton(n));
    }
}

class ClimbingStairsSolution {

    /*
     * 1. RECURSION
     *
     * TC: O(2^n) - Exponential time complexity
     * SC: O(n) - Recursive call stack
     *
     * HOW IT WORKS:
     * - At every step, the person can climb either 1 or 2 stairs.
     * - Therefore, we recursively explore both possibilities.
     * - To reach stair n, we can come from stair n-1 or n-2.
     * - Adds the number of ways from both possibilities.
     *
     * BASE CONDITION:
     * - If n == 0, we have reached the top.
     *   There is exactly one way: do nothing.
     * - If n == 1, there is exactly one way: take one step.
     *
     * PROBLEM:
     * - Recalculates the same subproblems multiple times.
     * - Contains overlapping subproblems.
     */

    public int usingRecusrion(int n) {

        // Base condition
        if (n == 0 || n == 1) {
            return 1;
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
     * - Stores the result of every calculated subproblem.
     * - If a subproblem is already solved, returns its stored result.
     * - Avoids repeated recursive calculations.
     *
     * IMPORTANT:
     * - DP array is initialized with -1.
     * - -1 indicates that the subproblem has not been solved yet.
     * - The same DP array is passed to every recursive call.
     */

    public int usingMemoization(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        int[] dpArray = new int[n + 1];

        Arrays.fill(dpArray, -1);

        return memoizationHelper(n, dpArray);
    }

    private int memoizationHelper(int n, int[] dpArray) {

        // Base condition
        if (n == 0 || n == 1) {
            return 1;
        }

        // Check whether the answer is already calculated.
        if (dpArray[n] != -1) {
            return dpArray[n];
        }

        // Calculate the result from smaller subproblems.
        int left = memoizationHelper(n - 1, dpArray);
        int right = memoizationHelper(n - 2, dpArray);

        // Store the calculated result.
        dpArray[n] = left + right;

        return dpArray[n];
    }


    /*
     * 3. TABULATION (BOTTOM-UP DP)
     *
     * TC: O(n)
     * SC: O(n) - DP array
     *
     * HOW IT WORKS:
     * - Converts recursion into iteration.
     * - Starts with the known base cases.
     * - Calculates the number of ways for every stair.
     * - Builds the answer from smaller subproblems.
     * - Does not use recursion.
     */

    public int usingTabulation(int n) {

        if (n <= 1) {
            return 1;
        }

        int[] dpArray = new int[n + 1];

        // Base cases
        dpArray[0] = 1;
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
     * SC: O(1) - Constant auxiliary space
     *
     * HOW IT WORKS:
     * - To calculate the current answer, we only need
     *   the previous two answers.
     * - Therefore, storing the entire DP array is unnecessary.
     * - Uses two variables instead of an additional array.
     * - Reduces auxiliary space from O(n) to O(1).
     */

    public int usingSpaceOptimizaton(int n) {

        if (n <= 1) {
            return 1;
        }

        int prev2 = 1;
        int prev = 1;

        for (int i = 2; i <= n; i++) {

            int curri = prev + prev2;

            prev2 = prev;
            prev = curri;
        }

        return prev;
    }
}
