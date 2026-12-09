package problems.p2301

import java.util.Arrays

/**
 * **LeetCode Performance:**
 * - Runtime: `22 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `52.04 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n * m + k)`
 * - Space: `O(C)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/match-substring-after-replacement/solutions/8640228/kotlin-onmk-22ms-oc-by-alexeyminkin-vmtw)
 */
class SolutionImpl2 : Solution {
    override fun matchReplacement(s: String, sub: String, mappings: Array<CharArray>): Boolean {
        val maps = Arrays.copyOf(maps, 1 shl 14)
        for (mapping in mappings)
            maps[(mapping[0].code shl 7) or mapping[1].code] = true
        val s = s.toCharArray()
        val sub = sub.toCharArray()
        outer@ for (i in 0..s.size - sub.size) {
            for (j in 0 until sub.size)
                if (!maps[(sub[j].code shl 7) or s[i + j].code]) continue@outer
            return true
        }
        return false
    }
}

private val maps = run {
    val maps = BooleanArray(1 shl 14)
    for (c in 'a'..'z')
        maps[(c.code shl 7) or c.code] = true
    for (c in 'A'..'Z')
        maps[(c.code shl 7) or c.code] = true
    for (c in '0'..'9')
        maps[(c.code shl 7) or c.code] = true
    maps
}