package problems.p2262

class SolutionImpl1 : Solution {
    override fun appealSum(s: String): Long {
        val charToLastIdx = IntArray(26) { -2 }
        val distLastIdxs = ArrayList<Int>()
        distLastIdxs.add(-1)
        var res = 0L
        for (i in 0 until s.length) {
            distLastIdxs.remove(charToLastIdx[s[i] - 'a'])
            var count = 1
            var prevI = i
            for (j in distLastIdxs.size - 1 downTo 0) {
                val l = distLastIdxs[j]
                res += (prevI - l) * count++
                prevI = l
            }
            distLastIdxs.add(i)
            charToLastIdx[s[i] - 'a'] = i
        }
        return res
    }
}