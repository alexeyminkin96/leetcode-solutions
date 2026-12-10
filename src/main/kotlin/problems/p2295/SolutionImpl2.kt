package problems.p2295

/**
 * **LeetCode Performance:**
 * - Runtime: `15 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `142.50 MB` (Beats `50.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n + m)`
 * - Space: `O(n + m)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/replace-elements-in-an-array/solutions/8641791/kotlin-onm-15ms-onm-primitives-only-by-a-wfeh)
 */
class SolutionImpl2 : Solution {
    override fun arrayChange(nums: IntArray, operations: Array<IntArray>): IntArray {
        val numToIdx = MapIntInt((nums.size + operations.size) shl 1)
        for (i in 0 until nums.size) numToIdx[nums[i]] = i
        for (operation in operations) {
            val i = numToIdx[operation[0]]
            numToIdx[operation[1]] = i
            nums[i] = operation[1]
        }
        return nums
    }

    private class MapIntInt(n: Int) {
        private val emptyKey = 0
        private val capacity = Integer.highestOneBit(Math.max(n, 16) - 1) shl 1
        private val keys = IntArray(capacity)
        private val values = IntArray(capacity)

        operator fun get(key: Int): Int {
            val pos = getPos(key)
            return values[pos]
        }

        operator fun set(key: Int, value: Int) {
            val pos = getPos(key)
            keys[pos] = key
            values[pos] = value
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