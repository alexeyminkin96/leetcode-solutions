package problems.p2262

/**
 * **LeetCode Performance:**
 * - Runtime: `5 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `50.95 MB` (Beats `-%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time complexity: **O(n)**
 * - Space complexity: **O(1)**
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/total-appeal-of-a-string/solutions/8658421/kotlin-on-5ms-o1-primitives-only-by-alex-u58e)
 */
class SolutionImpl3 : Solution {
    override fun appealSum(s: String): Long {
        val charToLastIdx = IntArray(26) { -1 }
        val distLastIdx = IntArray(27) { -1 }
        var res = 0L
        for (i in 0 until s.length) {
            var count = 1
            var j = 0
            while (distLastIdx[j] != charToLastIdx[s[i] - 'a']) j++
            while (j < 26) distLastIdx[j] = distLastIdx[++j]
            distLastIdx[j] = i
            while (j > 0) res += (distLastIdx[j] - distLastIdx[--j]) * count++
            charToLastIdx[s[i] - 'a'] = i
        }
        return res
    }
}