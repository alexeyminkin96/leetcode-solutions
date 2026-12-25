package problems.p0672

/**
 * **LeetCode Performance:**
 * - Runtime: `0 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `44.84 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(1)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/bulb-switcher-ii/solutions/8660883/kotlin-o1-0ms-o1-by-alexeyminkin-08k9)
 */
class SolutionImpl1 : Solution {
    override fun flipLights(n: Int, presses: Int): Int {
        if (presses == 0) return 1
        return when (n) {
            1 -> 2
            2 -> if (presses == 1) 3 else 4
            else -> when (presses) {
                1 -> 4
                2 -> 7
                else -> 8
            }
        }
    }
}
