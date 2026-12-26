package problems.p3842

class SolutionImpl1 : Solution {
    override fun toggleLightBulbs(bulbs: List<Int>): IntArray {
        var resSize = 0
        val on = IntArray(101)
        for (bulb in bulbs)
            resSize += ((++on[bulb] and 1) shl 1) - 1
        val res = IntArray(resSize)
        var resI = 0
        for (i in 0 until 101)
            if (on[i] and 1 == 1) res[resI++] = i
        return res
    }
}