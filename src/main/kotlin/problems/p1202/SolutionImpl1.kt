package problems.p1202

/**
 * **LeetCode Performance**
 * - Runtime: `21ms` (Beats `100.00%`)
 * - Memory: `95.80MB` (Beats `100.00%`)
 *
 * **Complexity**
 * - Time: `O((n + m) * α(n))`
 * - Space: `O(n)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631776/kotlin-onp-21ms-on-primitives-only-by-al-49ee)
 */
class SolutionImpl1 : Solution {
    override fun smallestStringWithSwaps(s: String, pairs: List<List<Int>>): String {
        val n = s.length
        val dsu = DSU(n)
        for (pair in pairs) dsu.union(pair[0], pair[1])
        val mapPartToIdxs = MapIntListInt(n)
        for (i in n - 1 downTo 0) mapPartToIdxs[dsu.find(i)] = i
        val res = CharArray(n)
        val counts = IntArray(26)
        for (i in 0 until n) {
            if (res[i] >= 'a') continue
            val part = dsu.find(i)
            var value = mapPartToIdxs[part]
            while (value != -1) {
                counts[s[value] - 'a']++
                value = mapPartToIdxs.nextValue(value)
            }
            var char = 0
            value = mapPartToIdxs[part]
            while (value != -1) {
                while (counts[char] == 0) char++
                counts[char]--
                res[value] = 'a' + char
                value = mapPartToIdxs.nextValue(value)
            }
        }
        return String(res)
    }

    private class DSU(n: Int) {
        private val parents = IntArray(n) { it }

        fun union(a: Int, b: Int) {
            parents[find(a)] = find(b)
        }

        fun find(x: Int): Int {
            if (parents[x] != x) parents[x] = find(parents[x])
            return parents[x]
        }
    }

    private class MapIntListInt(n: Int) {
        private val heads = IntArray(n) { -1 }
        private val next = IntArray(n)

        operator fun get(key: Int): Int {
            return heads[key]
        }

        operator fun set(key: Int, value: Int) {
            next[value] = heads[key]
            heads[key] = value
        }

        fun nextValue(value: Int): Int {
            return next[value]
        }
    }
}