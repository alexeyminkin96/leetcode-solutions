package problems.p3561

/**
 * **LeetCode Performance:**
 * - Runtime: `29 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `54.32 MB` (Beats `33.33%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/8635041/kotlin-on-30ms-on-by-alexeyminkin-kfz8)
 */
class SolutionImpl2 : Solution {
    override fun resultingString(s: String): String {
        val s = s.toCharArray()
        var l = 0
        fun isAdjacent(diff: Int): Boolean = diff == 1 || diff == -1 || diff == 25 || diff == -25
        for (r in 1 until s.size)
            if (l < 0 || !isAdjacent(s[l] - s[r])) s[++l] = s[r] else l--
        return String(s, 0, l + 1)
    }
}