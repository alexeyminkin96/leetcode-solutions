package problems.p2104

/**
 * **LeetCode Performance:**
 * - Runtime: `4 ms` (Beats 100.00% of Kotlin submissions)
 * - Memory: `50.98 MB` (Beats 87.50% of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/sum-of-subarray-ranges/solutions/8655145/kotlin-on-4ms-on-by-alexeyminkin-nl76)
 */
class SolutionImpl4 : Solution {
    override fun subArrayRanges(nums: IntArray): Long {
        return sum(nums, true) - sum(nums, false)
    }

    private fun sum(nums: IntArray, isMax: Boolean): Long {
        val n = nums.size
        val stack = IntArray(n)
        var stIdx = 0
        var res = 0L
        for (i in 0 until n) {
            while (stIdx > 0 && nums[i] > nums[stack[stIdx - 1]] == isMax)
                res += nums[stack[--stIdx]].toLong() * (stack[stIdx] - if (stIdx > 0) stack[stIdx - 1] else -1) * (i - stack[stIdx])
            stack[stIdx++] = i
        }
        while (stIdx > 0)
            res += nums[stack[--stIdx]].toLong() * (stack[stIdx] - if (stIdx > 0) stack[stIdx - 1] else -1) * (n - stack[stIdx])
        return res
    }
}