/*
1137. N-th Tribonacci Number
Solved
Easy
Topics
premium lock icon
Companies
Hint
The Tribonacci sequence Tn is defined as follows: 

T0 = 0, T1 = 1, T2 = 1, and Tn+3 = Tn + Tn+1 + Tn+2 for n >= 0.

Given n, return the value of Tn.

 

Example 1:

Input: n = 4
Output: 4
Explanation:
T_3 = 0 + 1 + 1 = 2
T_4 = 1 + 1 + 2 = 4
Example 2:

Input: n = 25
Output: 1389537
 

Constraints:

0 <= n <= 37
The answer is guaranteed to fit within a 32-bit integer, ie. answer <= 2^31 - 1. */

class NthTribonacciNumber{
    public static void main(String[] args) {
        NthTribonacciNumberSolution obj=new NthTribonacciNumberSolution();
        int n=5;
        System.out.println("Nth Tribonacci Number using Recursion: "+obj.usingRecursion(n));
        System.out.println("Nth Tribonacci Number using Memoization: "+obj.usingMemoization(n));
        System.out.println("Nth Tribonacci Number using Tabulation: "+obj.usingTabulation(n));
        System.out.println( "Nth Tribonacci Number using Space Optimization: "+obj.usingSpaceOptimization(n));
    }
}
class NthTribonacciNumberSolution{
    public int usingRecursion(int n){
        // base case
        if(n==0){
            return 0;
        }
        if(n<=2){
            return 1;
        }
        // recursive case
        return usingRecursion(n-1)+usingRecursion(n-2)+usingRecursion(n-3);
        
    }
    public int usingMemoization(int n){
        int dp[]=new int[n+1];
        // initialize the dp array with -1
        for(int i=0;i<dp.length;i++){
            dp[i]=-1;
        }
        return usingMemoizationhelper(n,dp);
    }

    private int usingMemoizationhelper(int n,int[] dp){
        // base case
        if(n==0){
            return 0;
        }
        if(n<=2){
            return 1;
        }
        // check if the value is already computed
        if(dp[n]!=-1){
            return dp[n];
        }
        // recursive case
        dp[n]=usingMemoizationhelper(n-1,dp)+usingMemoizationhelper(n-2,dp)+usingMemoizationhelper(n-3,dp);
        return dp[n];
    }

    public int usingTabulation(int n){
        int dp[]=new int[n+1];

        dp[0]=0;
        dp[1]=1;
        dp[2]=1;

        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2]+dp[i-3];
        }
        return dp[n];
    }

    public int usingSpaceOptimization(int n){
        if(n==0){
            return 0;
        }
        if(n<=2){
            return 1;
        }
        int a=0;
        int b=1;
        int c=1;
        int d=0;

        for(int i=3;i<=n;i++){
            d=a+b+c;
            a=b;
            b=c;
            c=d;
        }
        return d;
    }
}