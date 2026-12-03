/*
2498. Frog Jump II
Medium
Topics
premium lock icon
Companies
Hint
You are given a 0-indexed integer array stones sorted in strictly increasing order representing the positions of stones in a river.

A frog, initially on the first stone, wants to travel to the last stone and then return to the first stone. However, it can jump to any stone at most once.

The length of a jump is the absolute difference between the position of the stone the frog is currently on and the position of the stone to which the frog jumps.

More formally, if the frog is at stones[i] and is jumping to stones[j], the length of the jump is |stones[i] - stones[j]|.
The cost of a path is the maximum length of a jump among all jumps in the path.

Return the minimum cost of a path for the frog.

 

Example 1:


Input: stones = [0,2,5,6,7]
Output: 5
Explanation: The above figure represents one of the optimal paths the frog can take.
The cost of this path is 5, which is the maximum length of a jump.
Since it is not possible to achieve a cost of less than 5, we return it.
Example 2:


Input: stones = [0,3,9]
Output: 9
Explanation: 
The frog can jump directly to the last stone and come back to the first stone. 
In this case, the length of each jump will be 9. The cost for the path will be max(9, 9) = 9.
It can be shown that this is the minimum achievable cost.
 

Constraints:

2 <= stones.length <= 105
0 <= stones[i] <= 109
stones[0] == 0
stones is sorted in a strictly increasing order. */


/*
2498. Frog Jump II
Difficulty: Medium

APPROACH: GREEDY

The frog must:
1. Start at the first stone.
2. Visit every other stone at most once.
3. Reach the last stone.
4. Return to the first stone.

The objective is to minimize the maximum jump length.

*/

public class FrogJumpII {

    public static void main(String[] args) {

        FrogJumpIISolution f = new FrogJumpIISolution();

        int[] stones = {0, 2, 5, 6, 7};

        System.out.println("Maximum Jump: " + f.maxJump(stones));
    }
}

class FrogJumpIISolution {

    /*
     * GREEDY APPROACH
     *
     * TC: O(n) - Single traversal of the array.
     * SC: O(1) - Constant auxiliary space.
     *
     * HOW IT WORKS:
     *
     * - The frog travels forward by visiting alternate stones.
     * - After reaching the last stone, it returns by visiting
     *   the remaining skipped stones in reverse order.
     *
     * - Therefore, the important jump lengths are the distances
     *   between stones[i] and stones[i-2].
     *
     * - We calculate these distances and find the maximum.
     *
     * WHY GREEDY WORKS:
     *
     * - Every pair of stones at indices i and i-2 must have
     *   at least one of them connected through a jump of
     *   length at least stones[i] - stones[i-2].
     *
     * - The alternating-stone route achieves this lower bound.
     * - Hence, the maximum of these two-position gaps is optimal.
     */

    public int maxJump(int[] stones) {

        // Handle the initial jump and the return jump
        // when there are only two stones.
        int maxCost = stones[1] - stones[0];

        // Check the distance between every two-position gap.
        for (int i = 2; i < stones.length; i++) {

            int cost = stones[i] - stones[i - 2];

            // Keep track of the maximum jump length.
            maxCost = Math.max(maxCost, cost);
        }

        return maxCost;
    }
}
