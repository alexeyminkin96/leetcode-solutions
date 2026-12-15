package problems.p1992

class SolutionImpl2 : Solution {
    override fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land[0].size
        var count = 0
        for (i in 0 until m)
            for (j in 0 until n) {
                if (land[i][j] == 0) continue
                land[i][j] = if ((i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) ++count
                else if (i == 0 || land[i - 1][j] == 0) land[i][j - 1]
                else land[i - 1][j]
            }
        val res = Array(count) { IntArray(4) }
        for (i in 0 until m)
            for (j in 0 until n) {
                val cur = land[i][j] - 1
                if (cur == -1) continue
                if ((i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) {
                    res[cur][0] = i
                    res[cur][1] = j
                }
                if ((i == m - 1 || land[i + 1][j] == 0) && (j == n - 1 || land[i][j + 1] == 0)) {
                    res[cur][2] = i
                    res[cur][3] = j
                }
            }
        return res
    }
}