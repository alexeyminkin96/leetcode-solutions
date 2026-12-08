package problems.p2256

/**
 * **LeetCode Performance:**
 * - Runtime: `4 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `100.61 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/minimum-average-difference/solutions/8638946/kotlin-on-4ms-o1-by-alexeyminkin-397x)
 */
class SolutionImpl1 : Solution {
    override fun minimumAverageDifference(nums: IntArray): Int {
        val n = nums.size
        var rightSum = 0L
        for (num in nums) rightSum += num
        var leftSum = 0L
        var minDiff = Long.MAX_VALUE
        var minIdx = 0
        for (i in 0 until n) {
            leftSum += nums[i]
            rightSum -= nums[i]
            val diff = Math.abs(leftSum / (i + 1) - if (i == n - 1) 0L else rightSum / (n - 1 - i))
            if (diff < minDiff) {
                if (diff == 0L) return i
                minDiff = diff
                minIdx = i
            }
        }
        return minIdx
    }
}