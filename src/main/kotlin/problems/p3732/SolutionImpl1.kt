package problems.p3732

/**
 * **LeetCode Performance**
 * - Runtime: `4 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `103.08 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/solutions/8644422/kotlin-on-4ms-o1-by-alexeyminkin-typo)
 */
class SolutionImpl1 : Solution {
    override fun maxProduct(nums: IntArray): Long {
        var maxAbs = 0
        var preMaxAbs = 0
        for (num in nums) {
            val abs = Math.abs(num)
            if (abs > maxAbs) {
                preMaxAbs = maxAbs
                maxAbs = abs
            } else if (abs > preMaxAbs)
                preMaxAbs = abs
        }
        return 100_000L * maxAbs * preMaxAbs
    }
}