package problems.p2060

/**
 * **LeetCode Performance:**
 * - Runtime: `25 ms` (Beats 100.00% of Kotlin submissions)
 * - Memory: `50.92 MB` (Beats 100.00% of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n * m * D)`
 * - Space: `O(n * m * D)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/solutions/8655976/kotlin-on1n2d-25ms-on1n2d-primitives-onl-o3y8)
 */
class SolutionImpl1 : Solution {
    override fun possiblyEquals(s1: String, s2: String): Boolean {
        val n1 = s1.length
        val n2 = s2.length
        val visited = BooleanArray((n1 + 1) * (n2 + 1) * 2000)
        fun dfs(i1: Int, i2: Int, diff: Int): Boolean {
            val key = (i1 * (n2 + 1) + i2) * 2000 + diff + 1000
            if (visited[key]) return false
            visited[key] = true
            if (i1 == n1 && i2 == n2) return diff == 0
            if (i1 < n1 && s1[i1] < 'a') {
                var i = 0
                var d = 0
                while (i1 + i < n1 && s1[i1 + i] < 'a') {
                    d = d * 10 + (s1[i1 + i++] - '0')
                    if (dfs(i1 + i, i2, diff + d)) return true
                }
                return false
            }
            if (i2 < n2 && s2[i2] < 'a') {
                var i = 0
                var d = 0
                while (i2 + i < n2 && s2[i2 + i] < 'a') {
                    d = d * 10 + (s2[i2 + i++] - '0')
                    if (dfs(i1, i2 + i, diff - d)) return true
                }
                return false
            }
            return when {
                diff < 0 -> i1 < n1 && dfs(i1 + 1, i2, diff + 1)
                diff > 0 -> i2 < n2 && dfs(i1, i2 + 1, diff - 1)
                else -> i1 < n1 && i2 < n2 && s1[i1] == s2[i2] && dfs(i1 + 1, i2 + 1, 0)
            }
        }
        return dfs(0, 0, 0)
    }
}