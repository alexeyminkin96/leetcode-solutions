package problems.p3964

/**
 * **LeetCode Performance:**
 * - Runtime: `12 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `216.09 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/solutions/8665058/kotlin-on-12ms-o1-by-alexeyminkin-5uws)
 */
class SolutionImpl1 : Solution {
    override fun minLights(lights: IntArray): Int {
        val n = lights.size
        for (i in 0 until n)
            if (lights[i] > 0) lights[i]++
        for (i in 1 until n)
            lights[i] = Math.max(lights[i], lights[i - 1] - 1)
        for (i in n - 2 downTo 0)
            lights[i] = Math.max(lights[i], lights[i + 1] - 1)
        var res = 0
        var zeroCount = 0
        for (i in 0 until n)
            if (lights[i] == 0) zeroCount++
            else {
                res += (zeroCount + 2) / 3
                zeroCount = 0
            }
        res += (zeroCount + 2) / 3
        return res
    }
}