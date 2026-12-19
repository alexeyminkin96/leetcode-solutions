package problems.p1961

/**
 * **LeetCode Performance:**
 * - Runtime: `1 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `46.02 MB` (Beats `66.67%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/solutions/8653272/kotlin-on-1ms-o1-by-alexeyminkin-tj3b)
 */
class SolutionImpl1 : Solution {
    override fun isPrefixString(s: String, words: Array<String>): Boolean {
        val n = s.length
        var i = 0
        for (word in words) {
            if (n - i < word.length) return false
            for (c in word)
                if (c != s[i++]) return false
            if (i == n) return true
        }
        return false
    }
}