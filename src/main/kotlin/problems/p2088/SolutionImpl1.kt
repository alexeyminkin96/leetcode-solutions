package problems.p2088

/**
 * **LeetCode Performance**
 * - Runtime: `13 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `74.32 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(m * n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/solutions/8646825/kotlin-omn-13ms-on-by-alexeyminkin-6br1)
 */
class SolutionImpl1 : Solution {
    override fun countPyramids(grid: Array<IntArray>): Int {
        val m = grid.size
        val n = grid[0].size
        var dp = IntArray(n + 2)
        var nextDp = IntArray(n + 2)
        var res = 0
        fun nextRow(i: Int) {
            val row = grid[i]
            for (j in 0 until n) {
                val h = minOf(dp[j], dp[j + 1], dp[j + 2]) * row[j]
                nextDp[j + 1] = h + row[j]
                res += h
            }
            val t = dp
            dp = nextDp
            nextDp = t
        }
        System.arraycopy(grid[m - 1], 0, dp, 1, n)
        for (i in m - 2 downTo 0) nextRow(i)
        System.arraycopy(grid[0], 0, dp, 1, n)
        for (i in 1 until m) nextRow(i)
        return res
    }
}