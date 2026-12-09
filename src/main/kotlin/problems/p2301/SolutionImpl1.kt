package problems.p2301

class SolutionImpl1 : Solution {
    override fun matchReplacement(s: String, sub: String, mappings: Array<CharArray>): Boolean {
        val s = s.toCharArray()
        val sub = sub.toCharArray()
        val maps = BooleanArray(1 shl 14)
        for (mapping in mappings)
            maps[(mapping[0].code shl 7) or mapping[1].code] = true
        outer@ for (i in 0..s.size - sub.size) {
            for (j in 0 until sub.size)
                if (s[i + j] != sub[j] && !maps[(sub[j].code shl 7) or s[i + j].code]) continue@outer
            return true
        }
        return false
    }
}