package problems.p1201

/**
 * **LeetCode Performance**
 * - Runtime: `0 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `44.68 MB` (Beats `-%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(1)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/ugly-number-iii/solutions/8630694/kotlin-o1-0ms-o1-not-binary-search-by-al-vi9m)
 */
class SolutionImpl2 : Solution {
    override fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
        val lcmAB = lcm(a.toLong(), b.toLong())
        val lcmBC = lcm(b.toLong(), c.toLong())
        val lcmAC = lcm(a.toLong(), c.toLong())
        val lcmABC = lcm(lcmAB, c.toLong())

        val k = 1.0 / a + 1.0 / b + 1.0 / c - 1.0 / lcmAB - 1.0 / lcmBC - 1.0 / lcmAC + 1.0 / lcmABC
        var num = ((n - 3) / k).toLong()
        val uglyCount = num / a + num / b + num / c - num / lcmAB - num / lcmBC - num / lcmAC + num / lcmABC

        for (i in 0 until n - uglyCount)
            num = minOf((num / a + 1) * a, (num / b + 1) * b, (num / c + 1) * c)

        return num.toInt()
    }

    private fun lcm(a: Long, b: Long): Long {
        return a * b / gcd(a, b)
    }

    private fun gcd(a: Long, b: Long): Long {
        var a = a
        var b = b
        while (b != 0L) {
            val rem = a % b
            a = b
            b = rem
        }
        return a
    }
}