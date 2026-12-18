package problems.p3500

/**
 * **LeetCode Performance:**
 * - Runtime: `16 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `51.74 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n²)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/solutions/8652307/kotlin-on2-16ms-on-primitives-only-by-al-bxhb)
 */
class SolutionImpl1 : Solution {
    override fun minimumCost(nums: IntArray, cost: IntArray, k: Int): Long {
        val n = nums.size
        val dp = LongArray(n + 1)
        var numLeftSum = 0L
        var costRightSum = 0L
        for (co in cost) costRightSum += co
        dp[0] = costRightSum * k
        for (i in 0 until n) {
            numLeftSum += nums[i]
            costRightSum -= cost[i]
            var min = Long.MAX_VALUE
            var costSum = 0L
            for (j in i downTo 0) {
                costSum += cost[j]
                min = Math.min(min, numLeftSum * costSum + dp[j])
            }
            dp[i + 1] = min + costRightSum * k
        }
        return dp[n]
    }
}