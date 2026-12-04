/*

Code
Test Result
Testcase
Testcase
1911. Maximum Alternating Subsequence Sum
Medium
Topics
premium lock icon
Companies
Hint
The alternating sum of a 0-indexed array is defined as the sum of the elements at even indices minus the sum of the elements at odd indices.

For example, the alternating sum of [4,2,5,3] is (4 + 5) - (2 + 3) = 4.
Given an array nums, return the maximum alternating sum of any subsequence of nums (after reindexing the elements of the subsequence).

A subsequence of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order. For example, [2,7,4] is a subsequence of [4,2,3,7,2,1,4] (the underlined elements), while [2,4,2] is not.

 

Example 1:

Input: nums = [4,2,5,3]
Output: 7
Explanation: It is optimal to choose the subsequence [4,2,5] with alternating sum (4 + 5) - 2 = 7.
Example 2:

Input: nums = [5,6,7,8]
Output: 8
Explanation: It is optimal to choose the subsequence [8] with alternating sum 8.
Example 3:

Input: nums = [6,2,1,2,4,5]
Output: 10
Explanation: It is optimal to choose the subsequence [6,1,5] with alternating sum (6 + 5) - 1 = 10.
 

Constraints:

1 <= nums.length <= 105
1 <= nums[i] <= 105 */
class MaximumAlternatingSubsequenceSum {
    public static void main(String[] args) {
        int[] nums = {4, 2, 5, 3};
        maxAlternatingSumSolution obj = new maxAlternatingSumSolution();
        System.out.println("Maximum Alternating Sum: " + obj.maxAlternatingSum(nums));
        System.out.println("Maximum Alternating Sum using DP: " + obj.usingDP(nums, nums.length));
    }
}

class maxAlternatingSumSolution {
    public long maxAlternatingSum(int[] nums) {
        return solve(0, 0, nums);
    }

    private long solve(int index, int position, int[] nums) {

        // Base case
        if (index == nums.length) {
            return 0;
        }

        // Choice 1: Skip current element
        long skip = solve(index + 1, position, nums);

        // Choice 2: Pick current element
        long pick;

        if (position % 2 == 0) {
            pick = nums[index] + solve(index + 1, position + 1, nums);
        } else {
            pick = -nums[index] + solve(index + 1, position + 1, nums);
        }

        return Math.max(pick, skip);
    }

    public int usingDP(int[]nums,int n){
        int even=0;
        int odd=0;

        for(int num:nums){
            int newEven=Math.max(even,odd+num);
            int newOdd=Math.max(odd,even-num);
            even=newEven;
            odd=newOdd;
        }
        return even;
    }
}