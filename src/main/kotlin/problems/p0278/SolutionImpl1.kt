package problems.p0278

/**
 * **LeetCode Performance:**
 * - Runtime: `193 ms` (Beats `62.07%` of Kotlin submissions)
 * - Memory: `44.05 MB` (Beats `43.68%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(log n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/first-bad-version/solutions/8671530/kotlin-ologn-193ms-o1-by-alexeyminkin-8juh)
 */
class SolutionImpl1 : Solution {
    override fun firstBadVersion(n: Int): Int {
        var l = 1
        var r = n
        while (l < r) {
            val mid = (l + r) ushr 1
            if (isBadVersion(mid)) r = mid
            else l = mid + 1
        }
        return l
    }
}