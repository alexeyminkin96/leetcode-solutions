package problems.p2076

import java.util.Arrays

/**
 * **LeetCode Performance**
 * - Runtime: `29 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `94.55 MB` (Beats `16.67%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(n² + r log r + q * n)`
 * - Space: `O(n²)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/process-restricted-friend-requests/solutions/8628627/kotlin-on2rlogrqn-29ms-on2-primitives-on-8dar)
 */
class SolutionImpl2 : Solution {
    override fun friendRequests(n: Int, restrictions: Array<IntArray>, requests: Array<IntArray>): BooleanArray {
        val countOfBan = IntArray(n)
        val bans = Array(n) { IntArray(n) }
        for (restriction in restrictions) {
            bans[restriction[0]][countOfBan[restriction[0]]++] = restriction[1]
            bans[restriction[1]][countOfBan[restriction[1]]++] = restriction[0]
        }
        for (i in 0 until n) Arrays.sort(bans[i], 0, countOfBan[i])

        val countOfPart = IntArray(n) { 1 }
        val parts = Array(n) {
            val part = IntArray(n)
            part[0] = it
            part
        }

        val res = BooleanArray(requests.size)
        var partTemp = IntArray(n)
        var banTemp = IntArray(n)
        outer@ for (requestId in 0 until requests.size) {
            val request = requests[requestId]
            val ban0 = bans[request[0]]
            val ban0Size = countOfBan[request[0]]
            val ban1 = bans[request[1]]
            val ban1Size = countOfBan[request[1]]
            val part0 = parts[request[0]]
            val part0Size = countOfPart[request[0]]
            val part1 = parts[request[1]]
            val part1Size = countOfPart[request[1]]

            if (part0 === part1) {
                res[requestId] = true
                continue
            }

            var i0 = 0
            var i1 = 0
            while (i0 < ban0Size && i1 < part1Size)
                when {
                    ban0[i0] < part1[i1] -> i0++
                    ban0[i0] > part1[i1] -> i1++
                    else -> continue@outer
                }
            res[requestId] = true

            i0 = 0
            i1 = 0
            var resId = 0
            while (i0 < part0Size && i1 < part1Size)
                partTemp[resId++] = if (part0[i0] < part1[i1]) part0[i0++] else part1[i1++]
            while (i0 < part0Size) partTemp[resId++] = part0[i0++]
            while (i1 < part1Size) partTemp[resId++] = part1[i1++]

            resId = 0
            i0 = 0
            i1 = 0
            while (i0 < ban0Size && i1 < ban1Size)
                banTemp[resId++] = when {
                    ban0[i0] < ban1[i1] -> ban0[i0++]
                    ban0[i0] > ban1[i1] -> ban1[i1++]
                    else -> {
                        i0++
                        ban1[i1++]
                    }
                }
            while (i0 < ban0Size) banTemp[resId++] = ban0[i0++]
            while (i1 < ban1Size) banTemp[resId++] = ban1[i1++]

            for (i in 0 until part0Size + part1Size) {
                val p = partTemp[i]
                parts[p] = partTemp
                countOfPart[p] = part0Size + part1Size
                bans[p] = banTemp
                countOfBan[p] = resId
            }

            partTemp = part0
            banTemp = ban0
        }

        return res
    }
}