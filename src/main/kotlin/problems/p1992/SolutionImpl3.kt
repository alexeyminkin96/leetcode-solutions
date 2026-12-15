package problems.p1992

class SolutionImpl3 : Solution {
    override fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land[0].size
        val res = LongArray(n * m)
        var count = 0
        for (i in 0 until m)
            for (j in 0 until n) {
                if (land[i][j] == 0) continue
                land[i][j] =
                    if ((i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) (1 shl 18) or (i shl 9) or j
                    else if (i == 0 || land[i - 1][j] == 0) land[i][j - 1]
                    else land[i - 1][j]
                if ((i == m - 1 || land[i + 1][j] == 0) && (j == n - 1 || land[i][j + 1] == 0))
                    res[count++] = (land[i][j].toLong() shl 18) or (i.toLong() shl 9) or j.toLong()
            }
        return Array(count) { i ->
            val arr = IntArray(4)
            val v = res[i]
            arr[0] = (v shr 27).toInt() and 0x1FF
            arr[1] = (v shr 18).toInt() and 0x1FF
            arr[2] = (v shr 9).toInt() and 0x1FF
            arr[3] = v.toInt() and 0x1FF
            arr
        }
    }
}