/*
Frog Jump
Difficulty: MediumAccuracy: 49.55%Submissions: 243K+Points: 4Average Time: 15m
Given an integer array height[] where height[i] represents the height of the i-th stair, a frog starts from the first stair and wants to reach the last stair.

From any stair i, the frog has two options: it can either jump to the (i+1)th stair or the (i+2)th stair. The cost of a jump is the absolute difference in height between the two stairs.

Determine the minimum total cost required for the frog to reach the last stair.

Example:

Input: heights[] = [20, 30, 40, 20]
Output: 20
Explanation: Minimum cost is incurred when the frog jumps from stair 0 to 1 then 1 to 3:
jump from stair 0 to 1: cost = |30 - 20| = 10
jump from stair 1 to 3: cost = |20 - 30| = 10
Total Cost = 10 + 10 = 20
Input: heights[] = [30, 20, 50, 10, 40]
Output: 30
Explanation: Minimum cost will be incurred when frog jumps from stair 0 to 2 then 2 to 4:
jump from stair 0 to 2: cost = |50 - 30| = 20
jump from stair 2 to 4: cost = |40 - 50| = 10
Total Cost = 20 + 10 = 30
Constraints:

1 ≤ height.size() ≤ 105
0 ≤ height[i] ≤ 104 */

import java.util.*;

class FrogJumpCost {
    public static void main(String[] args) {

        FrogJumpCostSolution f = new FrogJumpCostSolution();

        int[] heights = {30, 10, 60, 10, 60, 50};

        // Approach 1: Recursion
        System.out.println(
            "Minimum cost using Recursion: "
            + f.usingRecusrion(heights, heights.length - 1)
        );

        // Approach 2: Memoization
        System.out.println(
            "Minimum cost using Memoization: "
            + f.usingMemoization(heights.length - 1, heights)
        );

        // Approach 3: Tabulation
        System.out.println(
            "Minimum cost using Tabulation: "
            + f.usingTabulation(heights.length, heights)
        );

        // Approach 4: Space Optimization
        System.out.println(
            "Minimum cost using Space Optimization: "
            + f.usingSpaceOptimizaton(heights.length, heights)
        );
    }
}

class FrogJumpCostSolution {

    // =========================================================
    // 1. RECURSION
    // =========================================================

    /*
       We start from the last stair and try to reach stair 0.

       From stair n, the frog has two choices:

       1. Jump from stair n-1 to stair n.
          Cost = f(n-1) + |arr[n] - arr[n-1]|

       2. Jump from stair n-2 to stair n.
          Cost = f(n-2) + |arr[n] - arr[n-2]|

       We return the minimum cost of these two choices.

       Base Case:
       If n == 0, we are already at the first stair.
       Therefore, cost = 0.

       TC: O(2^n) approximately
       SC: O(n) recursion stack
    */

    public int usingRecusrion(int[] arr, int n) {

        // Base condition
        if (n == 0) {
            return 0;
        }

        // Option 1: Frog jumps from the previous stair (n-1)
        int cost1 = usingRecusrion(arr, n - 1)
                  + Math.abs(arr[n] - arr[n - 1]);

        // Option 2: Frog jumps from stair (n-2)
        // Initially set to MAX_VALUE because this jump
        // is not possible when n == 1.
        int cost2 = Integer.MAX_VALUE;

        if (n > 1) {
            cost2 = usingRecusrion(arr, n - 2)
                  + Math.abs(arr[n] - arr[n - 2]);
        }

        // Return the minimum of both possible costs
        return Math.min(cost1, cost2);
    }


    // =========================================================
    // 2. MEMOIZATION (TOP-DOWN DP)
    // =========================================================

    /*
       Memoization avoids solving the same subproblem repeatedly.

       dp[n] stores the minimum cost required to reach stair n
       from stair 0.

       If dp[n] is already calculated, return its value.

       Otherwise, calculate the answer recursively and store it.

       TC: O(n)
       SC: O(n) DP array + O(n) recursion stack
    */

    public int memoizationHelper(int n, int arr[], int dp[]) {

        // Base condition
        if (n == 0) {
            return 0;
        }

        // If the answer is already calculated, reuse it
        if (dp[n] != -1) {
            return dp[n];
        }

        // Option 1: Jump from stair n-1
        int left = memoizationHelper(n - 1, arr, dp)
                 + Math.abs(arr[n] - arr[n - 1]);

        // Option 2: Jump from stair n-2
        int right = Integer.MAX_VALUE;

        if (n > 1) {
            right = memoizationHelper(n - 2, arr, dp)
                  + Math.abs(arr[n] - arr[n - 2]);
        }

        // Store the minimum cost in the DP array
        dp[n] = Math.min(left, right);

        return dp[n];
    }

    public int usingMemoization(int n, int arr[]) {

        // Create DP array to store answers of subproblems
        int[] dp = new int[n + 1];

        // -1 indicates that the answer has not been calculated
        Arrays.fill(dp, -1);

        // Start solving from the last stair
        return memoizationHelper(n, arr, dp);
    }


    // =========================================================
    // 3. TABULATION (BOTTOM-UP DP)
    // =========================================================

    /*
       In tabulation, we solve smaller subproblems first.

       dp[i] = Minimum cost required to reach stair i.

       Base Case:
       dp[0] = 0

       For every stair i, calculate:

       Option 1:
       dp[i-1] + |arr[i] - arr[i-1]|

       Option 2:
       dp[i-2] + |arr[i] - arr[i-2]|

       Store the minimum of both options.

       TC: O(n)
       SC: O(n) DP array
    */

    public int usingTabulation(int n, int arr[]) {

        // DP array stores minimum cost for every stair
        int dp[] = new int[n];

        // Base condition: No cost to stand on the first stair
        dp[0] = 0;

        // Calculate minimum cost for every remaining stair
        for (int i = 1; i < n; i++) {

            // Option 1: Jump from stair i-1
            int left = dp[i - 1]
                     + Math.abs(arr[i] - arr[i - 1]);

            // Option 2: Jump from stair i-2
            int right = Integer.MAX_VALUE;

            if (i > 1) {
                right = dp[i - 2]
                      + Math.abs(arr[i] - arr[i - 2]);
            }

            // Store the minimum cost to reach stair i
            dp[i] = Math.min(left, right);
        }

        // Return the minimum cost to reach the last stair
        return dp[n - 1];
    }


    // =========================================================
    // 4. SPACE OPTIMIZATION
    // =========================================================

    /*
       In tabulation, to calculate dp[i], we only need:

       dp[i-1] -> Previous stair's minimum cost
       dp[i-2] -> Two stairs before's minimum cost

       We do not need the complete DP array.

       Therefore, we replace the DP array with two variables.

       prev2 = dp[i-2]
       prev  = dp[i-1]

       After calculating curr:

       prev2 = prev
       prev  = curr

       TC: O(n)
       SC: O(1) auxiliary space
    */

    public int usingSpaceOptimizaton(int n, int arr[]) {

        // Initially, dp[0] = 0
        // Both variables represent the initial state
        int prev2 = 0;
        int prev = 0;

        for (int i = 1; i < n; i++) {

            // Option 1: Jump from stair i-1
            // prev represents dp[i-1]
            int left = prev
                     + Math.abs(arr[i] - arr[i - 1]);

            // Option 2: Jump from stair i-2
            // prev2 represents dp[i-2]
            int right = Integer.MAX_VALUE;

            if (i > 1) {
                right = prev2
                      + Math.abs(arr[i] - arr[i - 2]);
            }

            // Minimum cost to reach the current stair
            int curr = Math.min(left, right);

            // Shift the previous states for the next iteration
            prev2 = prev;
            prev = curr;
        }

        // prev stores the minimum cost to reach the last stair
        return prev;
    }
}
