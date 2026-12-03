/*
198. House Robber
Solved
Medium
Topics
premium lock icon
Companies
You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed, the only constraint stopping you from robbing each of them is that adjacent houses have security systems connected and it will automatically contact the police if two adjacent houses were broken into on the same night.

Given an integer array nums representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.

 

Example 1:

Input: nums = [1,2,3,1]
Output: 4
Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
Total amount you can rob = 1 + 3 = 4.
Example 2:

Input: nums = [2,7,9,3,1]
Output: 12
Explanation: Rob house 1 (money = 2), rob house 3 (money = 9) and rob house 5 (money = 1).
Total amount you can rob = 2 + 9 + 1 = 12.
 

Constraints:

1 <= nums.length <= 100
0 <= nums[i] <= 400
 
 */

import java.util.*;

class HouseRobber {

    public static void main(String[] args) {

        HouseRobberSolution h = new HouseRobberSolution();

        int[] arr = {2, 7, 9, 3, 1};

        // Approach 1: Recursion
        System.out.println(
            "Maximum money using Recursion: "
            + h.usingRecursion(arr, arr.length - 1)
        );

        // Approach 2: Memoization
        System.out.println(
            "Maximum money using Memoization: "
            + h.usingMemoization(arr, arr.length - 1)
        );

        // Approach 3: Tabulation
        System.out.println(
            "Maximum money using Tabulation: "
            + h.usingTabulation(arr, arr.length)
        );

        // Approach 4: Space Optimization
        System.out.println(
            "Maximum money using Space Optimization: "
            + h.usingSpaceOptimization(arr, arr.length)
        );
    }
}

class HouseRobberSolution {

    // =========================================================
    // 1. RECURSION
    // =========================================================

    /*
       We start from the last house and decide whether to rob it.

       At every house, we have two choices:

       1. PICK:
          Rob the current house.
          We cannot rob the adjacent previous house.
          Therefore, move to n-2.

          pick = arr[n] + f(n-2)

       2. NOT PICK:
          Skip the current house.
          We can move to the previous house.

          notPick = f(n-1)

       Return the maximum of both choices.

       Base Cases:

       If n < 0:
           No houses are available, so return 0.

       If n == 0:
           Only the first house is available.
           Return arr[0].

       TC: O(2^n) approximately
       SC: O(n) recursion stack
    */

    public int usingRecursion(int[] arr, int n) {

        // Base case: No house is available
        if (n < 0) {
            return 0;
        }

        // Base case: Only the first house is available
        if (n == 0) {
            return arr[0];
        }

        // Option 1: Rob the current house
        // Skip the adjacent previous house (n-1)
        int pick = arr[n] + usingRecursion(arr, n - 2);

        // Option 2: Do not rob the current house
        // Move to the previous house (n-1)
        int notPick = usingRecursion(arr, n - 1);

        // Return the maximum money from both choices
        return Math.max(pick, notPick);
    }


    // =========================================================
    // 2. MEMOIZATION (TOP-DOWN DP)
    // =========================================================

    /*
       Memoization avoids recalculating the same subproblems.

       dp[n] stores the maximum money that can be robbed
       from houses 0 to n.

       If dp[n] is already calculated, return it directly.

       Otherwise:
           Calculate pick and notPick.
           Store their maximum in dp[n].

       TC: O(n)
       SC: O(n) DP array + O(n) recursion stack
    */

    private int memoizationHelper(int n, int[] arr, int[] dp) {

        // Base case: No house is available
        if (n < 0) {
            return 0;
        }

        // Base case: Only the first house is available
        if (n == 0) {
            return arr[0];
        }

        // If the answer is already calculated, reuse it
        if (dp[n] != -1) {
            return dp[n];
        }

        // Option 1: Rob current house and skip previous house
        int pick = arr[n] + memoizationHelper(n - 2, arr, dp);

        // Option 2: Skip current house and consider previous house
        int notPick = memoizationHelper(n - 1, arr, dp);

        // Store the maximum result in the DP array
        dp[n] = Math.max(pick, notPick);

        return dp[n];
    }

    public int usingMemoization(int[] arr, int n) {

        // Create DP array to store answers of subproblems
        int[] dp = new int[n + 1];

        // -1 indicates that the answer has not been calculated
        Arrays.fill(dp, -1);

        // Start solving from the last house
        return memoizationHelper(n, arr, dp);
    }


    // =========================================================
    // 3. TABULATION (BOTTOM-UP DP)
    // =========================================================

    /*
       In tabulation, we solve smaller subproblems first.

       dp[i] = Maximum money that can be robbed
               from houses 0 to i.

       Base Case:
           dp[0] = arr[0]

       For every house i:

       Option 1: PICK
           arr[i] + dp[i-2]

       Option 2: NOT PICK
           dp[i-1]

       Store the maximum of both choices.

       Special handling:
           If i == 1, dp[i-2] is not available.
           So pick = arr[i].

       TC: O(n)
       SC: O(n) DP array
    */

    public int usingTabulation(int[] arr, int n) {

        // Create DP array for all houses
        int[] dp = new int[n];

        // Base case: Only the first house is available
        dp[0] = arr[0];

        // Calculate the maximum money for each remaining house
        for (int i = 1; i < n; i++) {

            // Option 1: Rob the current house
            int pick = arr[i];

            // If i > 1, add the best result from house i-2
            if (i > 1) {
                pick += dp[i - 2];
            }

            // Option 2: Skip the current house
            // Take the best result up to the previous house
            int notPick = dp[i - 1];

            // Store the maximum of both choices
            dp[i] = Math.max(pick, notPick);
        }

        // Return the maximum money from all houses
        return dp[n - 1];
    }


    // =========================================================
    // 4. SPACE OPTIMIZATION
    // =========================================================

    /*
       In tabulation, to calculate dp[i], we only need:

       dp[i-1] -> Maximum money up to the previous house
       dp[i-2] -> Maximum money up to two houses before

       We do not need the complete DP array.

       Therefore, replace the DP array with two variables.

       prev2 = dp[i-2]
       prev  = dp[i-1]

       PICK:
           arr[i] + prev2

       NOT PICK:
           prev

       After calculating curr:

           prev2 = prev
           prev = curr

       TC: O(n)
       SC: O(1) auxiliary space
    */

    public int usingSpaceOptimization(int[] arr, int n) {

        // Initially, dp[0] = arr[0]
        // prev2 represents dp[i-2]
        // prev represents dp[i-1]
        int prev2 = 0;
        int prev = arr[0];

        for (int i = 1; i < n; i++) {

            // Option 1: Rob current house
            // Add current money to the result from i-2
            int pick = arr[i] + prev2;

            // Option 2: Skip current house
            // Use the result from the previous house
            int notPick = prev;

            // Maximum money up to the current house
            int curr = Math.max(pick, notPick);

            // Shift previous states for the next iteration
            prev2 = prev;
            prev = curr;
        }

        // prev stores the maximum money from all houses
        return prev;
    }
}
