package problems.p3530

import java.util.Arrays

/**
 * **LeetCode Performance:**
 * - Runtime: `75 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `148.80 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n * 2^n)`
 * - Space: `O(2^n)`
 */
class SolutionImpl2 : Solution {
    override fun maxProfit(n: Int, edges: Array<IntArray>, score: IntArray): Int {
        if (edges.size == 0) {
            var sum = 0
            Arrays.sort(score)
            for (i in 0 until n)
                sum += score[i] * (i + 1)
            return sum
        }
        val parents = IntArray(n)
        for (edge in edges)
            parents[edge[1]] = parents[edge[1]] or (1 shl edge[0])
        val dp = IntArray(1 shl n) { -1 }
        dp[0] = 0
        for (mask in 0 until (1 shl n) - 1) {
            val sum = dp[mask]
            if (sum == -1) continue
            val count = Integer.bitCount(mask) + 1
            for (i in 0 until n) {
                val next = mask or (1 shl i)
                if (mask == next || next and parents[i] != parents[i]) continue
                dp[next] = Math.max(dp[next], sum + count * score[i])
            }
        }
        return dp[(1 shl n) - 1]
    }
}