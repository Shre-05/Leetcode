/*
238. Product of Array Except Self
Medium
Topics
premium lock icon
Companies
Hint
Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.

 

Example 1:

Input: nums = [1,2,3,4]
Output: [24,12,8,6]
Example 2:

Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
 

Constraints:

2 <= nums.length <= 105
-30 <= nums[i] <= 30
The input is generated such that answer[i] is guaranteed to fit in a 32-bit integer.
 

Follow up: Can you solve the problem in O(1) extra space complexity? (The output array does not count as extra space for space complexity analysis.) */

class ProductofArrayExceptSelf{
    public static void main(String[] args) {
        ProductofArrayExceptSelfSolution p=new ProductofArrayExceptSelfSolution();
        int[]arr={1,2,3,4};
        p.Brute(arr, arr.length);
        p.Better(arr, arr.length);
        System.out.println();
        p.optimal(arr, arr.length);
    }
}
class ProductofArrayExceptSelfSolution{

    public void Brute(int[]arr,int n){
        int[]ans=new int[n];
        
        for(int i=0;i<n;i++){
            ans[i]=1;
            for(int j=0;j<n;j++){
                if(i!=j){
                    ans[i]*=arr[j];
                    
                }
            }
        }
        for(int num:ans){
            System.out.print(num+" ");
        }
    }

    public void Better(int[]arr,int n){
        int []prefix=new int[n];
        int []suffix=new int[n];
        int[]ans=new int[n];

        prefix[0]=1;
        for(int i=1;i<n;i++){

            prefix[i]=prefix[i-1]*arr[i-1];
        }
        suffix[n-1]=1;
        for(int j=n-2;j>=0;j--){
            suffix[n-1]=1;
            suffix[j]=suffix[j+1]*arr[j+1];
        }

        for(int k=0;k<n;k++){
            ans[k]=1;
            ans[k]=prefix[k]*suffix[k];
        }

        for(int i=0;i<n;i++){
            System.out.print(ans[i]+" ");
        }
    }

    public void optimal(int[]arr,int n){
        int[]ans=new int[n];
        ans[0]=1;
        for(int i=1;i<n;i++){
            ans[i]=ans[i-1]*arr[i-1];
        }
        int suffix=1;
        for(int i=n-2;i>=0;i--){
            suffix*=arr[i+1];
            ans[i]*=suffix;

        }

        for(int i=0;i<n;i++){
            System.out.print(ans[i]+" ");
        }
    }
}