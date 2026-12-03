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
        int[] heights = {30,10,60,10,60,50};
        System.out.println("Minimum cost to reach the last stair: " + f.usingRecusrion(heights,heights.length-1));
        System.out.println("Minimum cost to reach the last stair using Memoization: " + f.usingMemoization(heights.length-1,heights));
        System.out.println("Minimum cost to reach the last stair using Tabulation: " + f.usingTabulation(heights.length,heights));
        System.out.println("Minimum cost to reach the last stair using Space Optimization: " + f.usingSpaceOptimizaton(heights.length,heights));
    }
}
class FrogJumpCostSolution {
    public int usingRecusrion(int[]arr,int n){
        // /base condition
        if(n==0){
            return 0;
        }
        int cost1=usingRecusrion(arr, n-1)+Math.abs(arr[n]-arr[n-1]);
        int cost2=Integer.MAX_VALUE;
        if(n>1){
        cost2=usingRecusrion(arr, n-2)+Math.abs(arr[n]-arr[n-2]);}

        return Math.min(cost1,cost2);
    }
    public int memoizationHelper(int n,int arr[],int dp[]){
        if(n==0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int left=memoizationHelper(n-1, arr, dp)+Math.abs(arr[n]-arr[n-1]);
        int right=Integer.MAX_VALUE;
        if(n>1){
            right=memoizationHelper(n-2, arr, dp)+Math.abs(arr[n]-arr[n-2]);
        }

        dp[n]=Math.min(left,right);

        return dp[n];
    }
    public int usingMemoization(int n,int arr[]){
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);

        return memoizationHelper(n, arr, dp);
    }

    public int usingTabulation(int n,int arr[]){
        int dp[]=new int[n+1];

        dp[0]=0;

        for(int i=1;i<n;i++){
            int left=dp[i-1]+Math.abs(arr[i]-arr[i-1]);
            int right=Integer.MAX_VALUE;
            if(i>1){
                right=dp[i-2]+Math.abs(arr[i]-arr[i-2]);
            }

            dp[i]=Math.min(left,right);
        }
        return dp[n-1];
    }

    public int usingSpaceOptimizaton(int n,int arr[]){
        int prev2=0;
        int prev=0;

        for(int i=1;i<n;i++){
            int left=prev2+Math.abs(arr[i]-arr[i-1]);
            int right=Integer.MAX_VALUE;
            if(n>1){
                right=prev+Math.abs(arr[i]-arr[i-2]);
            }

            int curr=Math.min(left,right);
            prev2=prev;
            prev=curr;
        }
        return prev;
    }
}