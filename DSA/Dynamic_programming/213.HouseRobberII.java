/*
213. House Robber II
Medium
Topics
premium lock icon
Companies
Hint
You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed. All houses at this place are arranged in a circle. That means the first house is the neighbor of the last one. Meanwhile, adjacent houses have a security system connected, and it will automatically contact the police if two adjacent houses were broken into on the same night.

Given an integer array nums representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.

 

Example 1:

Input: nums = [2,3,2]
Output: 3
Explanation: You cannot rob house 1 (money = 2) and then rob house 3 (money = 2), because they are adjacent houses.
Example 2:

Input: nums = [1,2,3,1]
Output: 4
Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
Total amount you can rob = 1 + 3 = 4.
Example 3:

Input: nums = [1,2,3]
Output: 3
 

Constraints: */

import java.util.*;

class HouseRobberII {

    public static void main(String[] args) {

        HouseRobberIISolution h = new HouseRobberIISolution();

        int[] arr = {2, 3, 2};

        // Approach 1: Recursion
        System.out.println(
            "Maximum money using Recursion: "
            + h.usingRecusrion(arr, arr.length));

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
class HouseRobberIISolution{
    public int usingRecusrion(int[]arr,int n){
        if(n==1){
            return arr[0];
        }

        ArrayList<Integer> first=new ArrayList<>();
        ArrayList<Integer> second=new ArrayList<>();

        // negleting last one
        for(int i=0;i<n-1;i++){
            first.add(arr[i]);
        }

        // negleting first one
        for(int i=1;i<n;i++){
            second.add(arr[i]);
        }
        int a=usingRecursionHelper(first, n-2);
        int b=usingRecursionHelper(second, n-2);
        return Math.max(a,b);

    }
    public int usingRecursionHelper(ArrayList<Integer>temp,int n){
      if(n==0){
        return temp.get(0);
      }
      if(n<0){
        return 0;
      }
      int pick=temp.get(n)+usingRecursionHelper(temp, n-2);
      int noPick=usingRecursionHelper(temp, n-1);

      return Math.max(pick,noPick);
    }

    public int usingMemoization(int[] arr,int n){ 

        if (n == 1) {
            return arr[0];
        }

        ArrayList<Integer> temp1 = new ArrayList<>();
        ArrayList<Integer> temp2 = new ArrayList<>();

        // Case 1: Exclude last house
        for (int i = 0; i < n - 1; i++) {
            temp1.add(arr[i]);
        }

        // Case 2: Exclude first house
        for (int i = 1; i < n; i++) {
            temp2.add(arr[i]);
        }

        int a = helperm(temp1);
        int b = helperm(temp2);

        return Math.max(a, b);
    }

    private int helperm(ArrayList<Integer> temp) {
        int n = temp.size();

        // DP array stores answers for each index
        int[] dp = new int[n + 1];

        // -1 means the answer has not been calculated
        Arrays.fill(dp, -1);

        return mainfunc(n - 1, temp, dp);
    }

    private int mainfunc(int n, ArrayList<Integer> temp, int[] dp) {

        if (n == 0) {
            return temp.get(0);
        }

        if (n < 0) {
            return 0;
        }

        // Return previously calculated answer
        if (dp[n] != -1) {
            return dp[n];
        }

        // Pick current house and move two indices back
        int pick = temp.get(n) + mainfunc(n - 2, temp, dp);

        // Skip current house and move one index back
        int nopick = mainfunc(n - 1, temp, dp);

        // Store the maximum result
        dp[n] = Math.max(pick, nopick);

        return dp[n];
    }

    public int usingTabulation(int[] arr,int n) {

        if (n == 1) {
            return arr[0];
        }

        ArrayList<Integer> temp1 = new ArrayList<>();
        ArrayList<Integer> temp2 = new ArrayList<>();

        // Case 1: Exclude last house
        for (int i = 0; i < n - 1; i++) {
            temp1.add(arr[i]);
        }

        // Case 2: Exclude first house
        for (int i = 1; i < n; i++) {
            temp2.add(arr[i]);
        }

        int a = helpert(temp1);
        int b = helpert(temp2);

        return Math.max(a, b);
    }

    private int helpert(ArrayList<Integer> temp) {
        int n = temp.size();

        int[] dp = new int[n];

        // Base case: only one house
        dp[0] = temp.get(0);

        // Fill DP array from left to right
        for (int i = 1; i < n; i++) {

            // Rob current house
            int pick = temp.get(i);

            // Add answer from two houses back
            if (i > 1) {
                pick += dp[i - 2];
            }

            // Skip current house
            int nopick = dp[i - 1];

            // Store maximum money till index i
            dp[i] = Math.max(pick, nopick);
        }

        return dp[n - 1];
    }

    public int usingSpaceOptimization(int[] arr,int n) {
        if (n == 1) {
            return arr[0];
        }

        ArrayList<Integer> temp1 = new ArrayList<>();
        ArrayList<Integer> temp2 = new ArrayList<>();

        // Case 1: Exclude last house
        for (int i = 0; i < n - 1; i++) {
            temp1.add(arr[i]);
        }

        // Case 2: Exclude first house
        for (int i = 1; i < n; i++) {
            temp2.add(arr[i]);
        }

        int a = helper(temp1);
        int b = helper(temp2);

        return Math.max(a, b);
    }

    private int helper(ArrayList<Integer> temp) {
        int n = temp.size();

        // Answer for index 0
        int prev = temp.get(0);

        // Answer for index -1
        int prev2 = 0;

        for (int i = 1; i < n; i++) {

            // Rob current house
            int pick = temp.get(i) + prev2;

            // Skip current house
            int nopick = prev;

            // Maximum money till current index
            int curr = Math.max(pick, nopick);

            // Move variables forward
            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}