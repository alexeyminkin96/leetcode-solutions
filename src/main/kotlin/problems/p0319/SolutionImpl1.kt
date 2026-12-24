package problems.p0319

/**
 * **LeetCode Performance:**
 * - Runtime: `0 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `45.04 MB` (Beats `25.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: **O(1)**
 * - Space: **O(1)**
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/bulb-switcher/solutions/8659737/kotlin-o1-0ms-o1-by-alexeyminkin-bwqz)
 */
class SolutionImpl1 : Solution {
    override fun bulbSwitch(n: Int): Int {
        return Math.sqrt(n.toDouble()).toInt()
    }
}