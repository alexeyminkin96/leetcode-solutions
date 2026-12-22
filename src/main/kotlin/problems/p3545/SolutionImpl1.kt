package problems.p3545

import java.util.Arrays

class SolutionImpl1 : Solution {
    override fun minDeletion(s: String, k: Int): Int {
        val counts = IntArray(26)
        for (c in s)
            counts[c - 'a']++ == 0
        Arrays.sort(counts)
        var res = 0
        for (i in 25 - k downTo 0)
            res += counts[i]
        return res
    }
}