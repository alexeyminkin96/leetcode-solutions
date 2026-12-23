package problems.p2262

class SolutionImpl2 : Solution {
    override fun appealSum(s: String): Long {
        val charToLastIdx = IntArray(26) { -1 }
        var sum = 0
        var res = 0L
        val s = s.toCharArray()
        for (i in 0 until s.size) {
            val c = s[i] - 'a'
            sum += i - charToLastIdx[c]
            res += sum
            charToLastIdx[c] = i
        }
        return res
    }
}