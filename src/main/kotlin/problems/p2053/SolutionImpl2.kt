package problems.p2053

/**
 * **LeetCode Performance:**
 * - Runtime: `5 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `49.23 MB` (Beats `33.33%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n)`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/kth-distinct-string-in-an-array/solutions/8667909/kotlin-on-5ms-on-primitives-only-by-alex-zu8m)
 */
class SolutionImpl2 : Solution {
    override fun kthDistinct(arr: Array<String>, k: Int): String {
        val counts = MapIntInt(arr.size)
        for (ar in arr) counts.incr(toInt(ar))
        var distCount = 0
        for (ar in arr)
            if (counts[toInt(ar)] == 1 && ++distCount == k) return ar
        return ""
    }

    private fun toInt(str: String): Int {
        var res = 0
        for (c in str)
            res = (res shl 5) or (c.code and 31)
        return res
    }

    private class MapIntInt(cap: Int) {
        private val capacity = Integer.highestOneBit(Math.max(cap, 16) - 1) shl 1
        private val keys = IntArray(capacity)
        private val emptyKey = 0
        private val values = IntArray(capacity)

        fun incr(key: Int): Int {
            val pos = getPos(key)
            keys[pos] = key
            return ++values[pos]
        }

        operator fun get(key: Int): Int {
            return values[getPos(key)]
        }

        private fun getPos(key: Int): Int {
            var pos = pos(key)
            while (pos < capacity && keys[pos] != emptyKey && keys[pos] != key) pos++
            if (pos == capacity) {
                pos = 0
                while (keys[pos] != emptyKey && keys[pos] != key) pos++
            }
            return pos
        }

        private fun pos(key: Int): Int {
            return hash(key) and (capacity - 1)
        }

        private fun hash(key: Int): Int {
            var x = key
            x = x xor (x ushr 16)
            x *= 0x7feb352d
            x = x xor (x ushr 15)
            x *= -0x7b935975
            x = x xor (x ushr 16)
            return x
        }
    }
}