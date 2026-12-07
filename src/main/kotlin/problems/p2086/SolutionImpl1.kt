package problems.p2086

/**
 * **LeetCode Performance:**
 * - Runtime: `5 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `50.32 MB` (Beats `75.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/8637566/kotlin-on-5ms-o1-by-alexeyminkin-fg5g)
 */
class SolutionImpl1 : Solution {
    override fun minimumBuckets(hamsters: String): Int {
        var res = 0
        var cur = 'F'
        var next = 'H'
        for (c in hamsters.toCharArray()) {
            val prev = cur
            cur = next
            next = c
            if (cur != 'H' || prev == 'F') continue
            if (prev == 'H' && next == 'H') return -1
            res++
            if (next == '.') next = 'F'
        }
        if (next == 'H')
            if (cur == 'H') return -1
            else if (cur == '.') res++
        return res
    }
}
