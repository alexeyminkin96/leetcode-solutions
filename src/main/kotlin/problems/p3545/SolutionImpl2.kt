package problems.p3545

/**
 * Performance:
 * - Runtime: 2 ms (Beats 100.00% of Kotlin submissions)
 * - Memory: 46.98 MB (Beats 50.00% of Kotlin submissions)
 *
 * Complexity:
 * - Time: O(n+C+N)
 * - Space: O(C+N)
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/solutions/8657190/kotlin-oncn-2ms-ocn-by-alexeyminkin-fpi5)
 */
class SolutionImpl2 : Solution {
    override fun minDeletion(s: String, k: Int): Int {
        val charCounts = IntArray(26)
        var remove = -k
        for (c in s) if (charCounts[c - 'a']++ == 0) remove++
        val countCounts = IntArray(17)
        for (charCount in charCounts) countCounts[charCount]++
        var res = 0
        var i = 1
        while (remove > 0) {
            val min = Math.min(countCounts[i], remove)
            res += min * i++
            remove -= min
        }
        return res
    }
}