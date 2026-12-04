/*
746. Min Cost Climbing Stairs
Easy
Topics
premium lock icon
Companies
Hint
You are given an integer array cost where cost[i] is the cost of ith step on a staircase.

Once you pay the cost, you can either climb one or two steps.

You can either start from the step with index 0, or the step with index 1.

Return the minimum cost to reach the top of the staircase, which is the position just past the last step (index cost.length).

 

Example 1:

Input: cost = [10,15,20]
Output: 15
Explanation: You will start at index 1.
- Pay 15 and climb two steps to reach the top.
The total cost is 15.
Example 2:

Input: cost = [1,100,1,1,1,100,1,1,100,1]
Output: 6
Explanation: You will start at index 0.
- Pay 1 and climb two steps to reach index 2.
- Pay 1 and climb two steps to reach index 4.
- Pay 1 and climb two steps to reach index 6.
- Pay 1 and climb one step to reach index 7.
- Pay 1 and climb two steps to reach index 9.
- Pay 1 and climb one step to reach the top.
The total cost is 6.
 

Constraints:

2 <= cost.length <= 1000
0 <= cost[i] <= 999 */
import java.util.*;
class MinCostClimbingStairs{
    public static void main(String[] args) {

        int[] cost = {1, 100, 1, 1, 1, 100, 1, 1, 100, 1};
        MinCostClimbingStairsSolution obj=new MinCostClimbingStairsSolution();
        System.out.println(obj.usingRecursion(cost, cost.length-1));
        System.out.println(obj.usingMeoizatiob(cost, cost.length-1));
        System.out.println(obj.usingTabuulation(cost, cost.length));
        System.out.println(obj.usingSpcaeOptimization(cost, cost.length));

    }
}
class MinCostClimbingStairsSolution{
    public int usingRecursion(int[]arr,int n){
        // base case
        if(n==0||n==1){
            return arr[n];
        }
        // conditions
        return arr[n]+Math.min(usingRecursion(arr, n-1), usingRecursion(arr, n-2));
    }

    public int usingMeoizatiob(int[]arr,int n){
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);

        // base case
        if(n==0||n==1){
            return arr[n];
        }

        return memoizationHelper(arr,n,dp);
    }

    private int memoizationHelper(int[]arr,int n,int[]dp){
        if(n==0||n==1){
            return arr[n];
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=arr[n]+Math.min(memoizationHelper(arr, n-1, dp),memoizationHelper(arr, n-2, dp));
        return dp[n];
    }

    public int usingTabuulation(int[]arr,int n){
        int[]dp=new int[n+1];
        dp[0]=arr[0];
        dp[1]=arr[1];

        for(int i=2;i<n;i++){
            dp[i]=arr[i]+Math.min(usingTabuulation(arr, n-1),usingTabuulation(arr, n-2));
        }
        return dp[n-1];
    }

    public int usingSpcaeOptimization(int[]arr,int n){
        if(n==0||n==1){
            return arr[n];
        }
        int prev2=arr[0];
        int prev=arr[1];

        for(int i=2;i<n;i++){
            int curr=arr[i]+Math.min(prev,prev2);
            prev2=prev;
            prev=curr;
        }
        return prev;
    }
}