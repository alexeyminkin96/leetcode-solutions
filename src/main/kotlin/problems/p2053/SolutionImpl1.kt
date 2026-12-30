package problems.p2053

class SolutionImpl1 : Solution {
    override fun kthDistinct(arr: Array<String>, k: Int): String {
        val counts = HashMap<String, Int>()
        for (ar in arr)
            counts[ar] = (counts[ar] ?: 0) + 1
        var distCount = 0
        for (ar in arr)
            if (counts[ar] == 1 && ++distCount == k) return ar
        return ""
    }
}
