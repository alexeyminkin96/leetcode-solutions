package problems.p2097

/**
 * **LeetCode Performance**
 * - Runtime: `137 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `230.42 MB` (Beats `42.86%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(n)`
 * - Space: `O(n)`
 */
class SolutionImpl2 : Solution {
    override fun validArrangement(pairs: Array<IntArray>): Array<IntArray> {
        val n = pairs.size
        val edges = HashMap<Int, MutableList<Int>>()
        val count = MapIntInt(n + 1)

        for (pair in pairs) {
            edges.getOrPut(pair[0]) { ArrayList() }.add(pair[1])
            count.incr(pair[0])
            count.decr(pair[1])
        }

        var first = pairs[0][0]
        for (pair in pairs)
            if (count[pair[0]] == 1) {
                first = pair[0]
                break
            }

        val stack = StackInt(n + 1)
        stack.add(first)

        var r = n - 1
        val res = Array(n) { IntArray(2) }

        while (stack.isNotEmpty()) {
            val num = stack.peek()
            val list = edges[num]

            if (!list.isNullOrEmpty()) {
                stack.add(list.removeAt(list.size - 1))
            } else {
                stack.poll()
                if (stack.isNotEmpty()) {
                    res[r][0] = stack.peek()
                    res[r--][1] = num
                }
            }
        }

        return res
    }

    private class StackInt(n: Int) {
        private val array = IntArray(n)
        private var size = 0

        fun add(num: Int) {
            array[size++] = num
        }

        fun poll(): Int = array[--size]
        fun peek(): Int = array[size - 1]
        fun isNotEmpty(): Boolean = size != 0
    }

    private class MapIntInt(cap: Int) {
        private val emptyKey = -1
        private val capacity = Integer.highestOneBit(Math.max(cap * 2, 16) - 1) shl 1
        private val keys = IntArray(capacity) { emptyKey }
        private val values = IntArray(capacity)

        operator fun get(key: Int): Int {
            val pos = getPos(key)
            return values[pos]
        }

        fun incr(key: Int) {
            val pos = getPos(key)
            keys[pos] = key
            values[pos]++
        }

        fun decr(key: Int) {
            val pos = getPos(key)
            keys[pos] = key
            values[pos]--
        }

        private fun getPos(key: Int): Int {
            var pos = pos(key)
            while (pos < capacity && keys[pos] != emptyKey && keys[pos] != key)
                pos++
            if (pos == capacity) {
                pos = 0
                while (keys[pos] != emptyKey && keys[pos] != key)
                    pos++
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