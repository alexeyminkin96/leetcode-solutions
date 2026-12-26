package problems.p3842

/**
 * **LeetCode Performance:**
 * - Runtime: `4 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `52.04 MB` (Beats `77.78%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/toggle-light-bulbs/solutions/8662754/kotlin-on-4ms-o1-by-alexeyminkin-h6pu)
 */
class SolutionImpl2 : Solution {
    override fun toggleLightBulbs(bulbs: List<Int>): IntArray {
        var f50 = 0L
        var l50 = 0L
        for (bulb in bulbs)
            if (bulb <= 50)
                f50 = f50 xor (1L shl bulb)
            else
                l50 = l50 xor (1L shl (bulb - 50))
        val res = IntArray(f50.countOneBits() + l50.countOneBits())
        var resI = 0
        while (f50 > 0) {
            res[resI++] = f50.countTrailingZeroBits()
            f50 = f50 xor f50.takeLowestOneBit()
        }
        while (l50 > 0) {
            res[resI++] = l50.countTrailingZeroBits() + 50
            l50 = l50 xor l50.takeLowestOneBit()
        }
        return res
    }
}