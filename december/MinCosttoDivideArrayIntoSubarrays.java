//Date:18-12-2026
// problem title: 3500. Minimum Cost to Divide Array Into Subarrays
// problem link: https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/description/?envType=daily-question&envId=2026-12-18

public class MinCosttoDivideArrayIntoSubarrays {

    // Approach 1: brute force approach using recursion to find the minimum cost to divide the array into subarrays
    // class Solution {

    //     public long minimumCost(int[] nums, int[] cost, int k) {

    //         int n = nums.length;

    //         long[] prefixNums = new long[n + 1];
    //         long[] prefixCost = new long[n + 1];

    //         for (int i = 0; i < n; i++) {
    //             prefixNums[i + 1] = prefixNums[i] + nums[i];
    //             prefixCost[i + 1] = prefixCost[i] + cost[i];
    //         }

    //         return solve(0, 1, prefixNums, prefixCost, k, n);
    //     }

    //     private long solve(int start, int segment,
    //             long[] prefixNums,
    //             long[] prefixCost,
    //             int k, int n) {

    //         if (start == n) {
    //             return 0;
    //         }

    //         long minCost = Long.MAX_VALUE;

    //         for (int end = start; end < n; end++) {

    //             long numsSum = prefixNums[end + 1];

    //             long costSum = prefixCost[end + 1] - prefixCost[start];

    //             long currentCost = (numsSum + (long) k * segment) * costSum;

    //             long remainingCost = solve(end + 1, segment + 1,
    //                     prefixNums, prefixCost, k, n);

    //             minCost = Math.min(
    //                     minCost, currentCost + remainingCost);
    //         }

    //         return minCost;
    //     }
    // }

    // approach 2: dynamic programming approach to find the minimum cost to divide the array into subarrays
    
    class Solution {

        public long minimumCost(int[] nums, int[] cost, int k) {

            int n = nums.length;

            long[] prefixNums = new long[n + 1];
            long[] prefixCost = new long[n + 1];

            // Step 1: Calculate prefix sums
            for (int i = 0; i < n; i++) {

                prefixNums[i + 1] = prefixNums[i] + nums[i];

                prefixCost[i + 1] = prefixCost[i] + cost[i];
            }

            // Step 2: Initialize DP
            long[] dp = new long[n + 1];

            dp[0] = 0;

            // Step 3: Try every possible partition
            for (int i = 1; i <= n; i++) {

                dp[i] = Long.MAX_VALUE;

                for (int j = 0; j < i; j++) {

                    long numsSum = prefixNums[i];

                    long costSum = prefixCost[i] - prefixCost[j];

                    long currentCost = dp[j]
                            + numsSum * costSum
                            + (long) k *
                                    (prefixCost[n] - prefixCost[j]);

                    dp[i] = Math.min(dp[i], currentCost);
                }
            }

            return dp[n];
        }
    }

    public static void main(String[] args) {
        Solution solution = new MinCosttoDivideArrayIntoSubarrays().new Solution();
        int[] nums = { 1, 2, 3 };
        int[] cost = { 1, 2, 3 };
        int k = 1;
        long result = solution.minimumCost(nums, cost, k);
        System.out.println("Minimum Cost: " + result);
    }

}