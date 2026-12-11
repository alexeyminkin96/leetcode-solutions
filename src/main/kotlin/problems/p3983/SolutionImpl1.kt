package problems.p3983

/**
 * Performance:
 * - Runtime: `11 ms` (Beats 100.00% of Kotlin submissions)
 * - Memory: `52.38 MB` (Beats 100.00% of Kotlin submissions)
 *
 * Complexity:
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/subsequence-after-one-replacement/solutions/8642982/kotlin-on-11ms-o1-by-alexeyminkin-fth6)
 */
class SolutionImpl1 : Solution {
    override fun canMakeSubsequence(s: String, t: String): Boolean {
        val sLength = s.length
        val s = s.toCharArray()
        var iNotReplaced = 0
        var iReplaced = 0
        for (cT in t.toCharArray()) {
            iReplaced = if (cT == s[iReplaced]) iReplaced + 1 else Math.max(iReplaced, iNotReplaced + 1)
            if (iReplaced == sLength) return true
            if (cT == s[iNotReplaced]) iNotReplaced++
        }
        return false
    }
}