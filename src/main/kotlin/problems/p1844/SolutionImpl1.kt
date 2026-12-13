package problems.p1844

/**
 * **LeetCode Performance:**
 * - Runtime: `0 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `45.35 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/replace-all-digits-with-characters/solutions/8645933/kotlin-on-0ms-on-by-alexeyminkin-jq90)
 */
class SolutionImpl1 : Solution {
    override fun replaceDigits(s: String): String {
        val res = s.toCharArray()
        for (i in 0 until (s.length shr 1))
            res[(i shl 1) + 1] = res[i shl 1] + (res[(i shl 1) + 1] - '0')
        return String(res)
    }
}