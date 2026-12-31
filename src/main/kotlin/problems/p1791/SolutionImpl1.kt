package problems.p1791

/**
 * **LeetCode Performance:**
 * - Runtime: `0 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `123.93 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(1)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/find-center-of-star-graph/solutions/8670120/kotlin-o1-0ms-o1-by-alexeyminkin-epsc)
 */
class SolutionImpl1 : Solution {
    override fun findCenter(edges: Array<IntArray>): Int {
        return if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) edges[0][0] else edges[0][1]
    }
}