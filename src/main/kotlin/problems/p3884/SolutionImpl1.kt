package problems.p3884

/**
 * **LeetCode Performance:**
 * - Runtime: `1 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `46.09 MB` (Beats `25.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/first-matching-character-from-both-ends/solutions/8633961/kotlin-on-1ms-o1-by-alexeyminkin-a36o)
 */
class SolutionImpl1 : Solution {
    override fun firstMatchingIndex(s: String): Int {
        val n = s.length
        for (i in 0 until ((n + 1) shr 1))
            if (s[i] == s[n - 1 - i]) return i
        return -1
    }
}