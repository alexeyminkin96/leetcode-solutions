package problems.p3738

/**
 * **LeetCode Performance:**
 * - Runtime: `8 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `136.29 MB` (Beats `81.82%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/solutions/8649796/kotlin-on-8ms-o1-by-alexeyminkin-26qx)
 */
class SolutionImpl1 : Solution {
    override fun longestSubarray(nums: IntArray): Int {
        val n = nums.size
        var res = 0
        var prevLen = 0
        var s1 = 0
        while (s1 < n) {
            var s2 = s1 + 1
            while (s2 < n && nums[s2] >= nums[s2 - 1]) s2++
            res = Math.max(
                res,
                s2 - s1 +
                    if (prevLen > 1 && ((nums[s1 - 2] <= nums[s1]) || (s2 - s1 > 1 && nums[s1 - 1] <= nums[s1 + 1])))
                        prevLen else 1
            )
            prevLen = s2 - s1
            s1 = s2
        }
        return Math.min(res, n)
    }
}