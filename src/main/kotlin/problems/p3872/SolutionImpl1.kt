package problems.p3872

/**
 * **LeetCode Performance:**
 * - Runtime: `19 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `169.58 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/solutions/8651238/kotlin-on-19ms-on-by-alexeyminkin-7r23)
 */
class SolutionImpl1 : Solution {
    override fun longestArithmetic(nums: IntArray): Int {
        val n = nums.size
        val l = IntArray(n)
        val r = IntArray(n)
        l[0] = 1
        l[1] = 2
        r[n - 1] = 1
        r[n - 2] = 2
        for (i in 2 until n)
            l[i] = if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) l[i - 1] + 1 else 2
        for (i in n - 3 downTo 0)
            r[i] = if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) r[i + 1] + 1 else 2
        var res = Math.max(l[n - 2], r[1]) + 1
        for (i in 1 until n - 1) {
            res = maxOf(res, l[i - 1] + 1, r[i + 1] + 1)
            val diff = nums[i + 1] - nums[i - 1]
            if (diff and 1 == 1) continue
            val left = if (i > 1 && nums[i - 1] - nums[i - 2] == diff shr 1) l[i - 1] else 1
            val right = if (i < n - 2 && nums[i + 2] - nums[i + 1] == diff shr 1) r[i + 1] else 1
            res = Math.max(res, left + right + 1)
        }
        return res
    }
}