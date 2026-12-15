package problems.p1992

class SolutionImpl4 : Solution {
    override fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land[0].size
        val res = ArrayList<IntArray>()
        for (i in 0 until m)
            for (j in 0 until n)
                if (land[i][j] == 1 && (i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) {
                    val arr = IntArray(4)
                    arr[0] = i
                    arr[1] = j
                    var rI = i
                    var bJ = j
                    while (rI < m - 1 && land[rI + 1][bJ] == 1) rI++
                    while (bJ < n - 1 && land[rI][bJ + 1] == 1) bJ++
                    arr[2] = rI
                    arr[3] = bJ
                    res.add(arr)
                }
        return res.toTypedArray()
    }
}