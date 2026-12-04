package problems.p4125

/**
 * **LeetCode Performance:**
 * - Runtime: `2 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `50.29 MB` (Beats `97.30%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/find-the-mirror-exception/solutions/8634063/kotlin-on-2ms-oc-by-alexeyminkin-ra3e)
 */
class SolutionImpl1 : Solution {
    override fun findMirrorException(nums: IntArray): Int {
        val presents = BooleanArray(101)
        for (num in nums) presents[num] = true
        for (num in nums) {
            val mir = when {
                num < 10 -> continue
                num == 100 -> 1
                else -> num / 10 + num % 10 * 10
            }
            if (!presents[mir]) return num
        }
        return -1
    }
}