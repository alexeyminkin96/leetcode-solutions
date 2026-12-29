package problems.p3530

import java.util.Arrays

class SolutionImpl1 : Solution {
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
        val dp = IntArray(1 shl n)
        for (mask in 1 until (1 shl n)) {
            val count = Integer.bitCount(mask)
            var sum = 0
            for (i in 0 until n) {
                if (mask and (1 shl i) == 0) continue
                val prev = mask - (1 shl i)
                if (prev and parents[i] != parents[i] || dp[prev] == -1) continue
                sum = Math.max(sum, dp[prev] + count * score[i])
            }
            dp[mask] = if (sum == 0) -1 else sum
        }
        return dp[(1 shl n) - 1]
    }
}