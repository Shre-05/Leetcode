/*
740. Delete and Earn
Solved
Medium
Topics
premium lock icon
Companies
Hint
You are given an integer array nums. You want to maximize the number of points you get by performing the following operation any number of times:

Pick any nums[i] and delete it to earn nums[i] points. Afterwards, you must delete every element equal to nums[i] - 1 and every element equal to nums[i] + 1.
Return the maximum number of points you can earn by applying the above operation some number of times.

 

Example 1:

Input: nums = [3,4,2]
Output: 6
Explanation: You can perform the following operations:
- Delete 4 to earn 4 points. Consequently, 3 is also deleted. nums = [2].
- Delete 2 to earn 2 points. nums = [].
You earn a total of 6 points.
Example 2:

Input: nums = [2,2,3,3,3,4]
Output: 9
Explanation: You can perform the following operations:
- Delete a 3 to earn 3 points. All 2's and 4's are also deleted. nums = [3,3].
- Delete a 3 again to earn 3 points. nums = [3].
- Delete a 3 once more to earn 3 points. nums = [].
You earn a total of 9 points.
 

Constraints:

1 <= nums.length <= 2 * 104
1 <= nums[i] <= 104 */


import java.util.*;

class DeleteandEarn {

    public static void main(String[] args) {

        int[] nums = {2, 2, 3, 3, 3, 4};

        DeleteandEarnSolution obj = new DeleteandEarnSolution();

        // Preprocessing
        int[] points = obj.createPoints(nums);
        int n = points.length - 1;

        System.out.println("Recursion: " +
                obj.usingRecursion(points, n));

        System.out.println("Memoization: " +
                obj.usingMemoization(points, n));

        System.out.println("Tabulation: " +
                obj.usingTabulation(points, n));

        System.out.println("Space Optimization: " +
                obj.usingSpaceOptimization(points, n));
    }
}

class DeleteandEarnSolution {

    // Preprocessing: Convert nums into total points
    public int[] createPoints(int[] nums) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] points = new int[max + 1];

        for (int num : nums) {
            points[num] += num;
        }

        return points;
    }

    // 1. Recursion
    public int usingRecursion(int[] points, int n) {

        if (n < 0) {
            return 0;
        }

        int take = points[n] + usingRecursion(points, n - 2);

        int notTake = usingRecursion(points, n - 1);

        return Math.max(take, notTake);
    }

    // 2. Memoization
    public int usingMemoization(int[] points, int n) {

        int[] dp = new int[n + 1];

        Arrays.fill(dp, -1);

        return usingMemoizationHelper(points, n, dp);
    }

    private int usingMemoizationHelper(int[] points, int n, int[] dp) {

        if (n < 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int take = points[n] + usingMemoizationHelper(points, n - 2, dp);

        int notTake = usingMemoizationHelper(points, n - 1, dp);

        return dp[n] = Math.max(take, notTake);
    }

    // 3. Tabulation
    public int usingTabulation(int[] points, int n) {

        int[] dp = new int[n + 1];

        dp[0] = points[0];

        for (int i = 1; i <= n; i++) {

            int take = points[i];

            if (i > 1) {
                take += dp[i - 2];
            }

            int notTake = dp[i - 1];

            dp[i] = Math.max(take, notTake);
        }

        return dp[n];
    }

    // 4. Space Optimization
    public int usingSpaceOptimization(int[] points, int n) {

        int prev2 = 0;
        int prev = 0;

        for (int i = 0; i <= n; i++) {

            int take = points[i] + prev2;

            int notTake = prev;

            int curr = Math.max(take, notTake);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}
