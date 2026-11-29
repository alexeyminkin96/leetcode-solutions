package problems.p2076

import java.util.Arrays

class SolutionImpl1 : Solution {
    override fun friendRequests(n: Int, restrictions: Array<IntArray>, requests: Array<IntArray>): BooleanArray {
        val countOfDen = IntArray(n)
        for (restriction in restrictions) {
            countOfDen[restriction[0]]++
            countOfDen[restriction[1]]++
        }
        val bans = Array(n) { IntArray(countOfDen[it]) }
        for (restriction in restrictions) {
            bans[restriction[0]][--countOfDen[restriction[0]]] = restriction[1]
            bans[restriction[1]][--countOfDen[restriction[1]]] = restriction[0]
        }
        for (ban in bans) Arrays.sort(ban)

        val part = Array(n) { intArrayOf(it) }

        val res = BooleanArray(requests.size)
        outer@ for (requestId in 0 until requests.size) {
            val request = requests[requestId]
            val ban0 = bans[request[0]]
            val ban1 = bans[request[1]]
            val part0 = part[request[0]]
            val part1 = part[request[1]]

            if (part0 === part1) {
                res[requestId] = true
                continue
            }

            var i0 = 0
            var i1 = 0
            while (i0 < ban0.size && i1 < part1.size)
                when {
                    ban0[i0] < part1[i1] -> i0++
                    ban0[i0] > part1[i1] -> i1++
                    else -> continue@outer
                }
            res[requestId] = true

            val newPart = IntArray(part0.size + part1.size)
            i0 = 0
            i1 = 0
            var resId = 0
            while (i0 < part0.size && i1 < part1.size)
                newPart[resId++] = if (part0[i0] < part1[i1]) part0[i0++] else part1[i1++]
            while (i0 < part0.size) newPart[resId++] = part0[i0++]
            while (i1 < part1.size) newPart[resId++] = part1[i1++]
            for (p in newPart) part[p] = newPart

            i0 = 0
            i1 = 0
            var uniqueCount = ban0.size + ban1.size
            while (i0 < ban0.size && i1 < ban1.size)
                when {
                    ban0[i0] < ban1[i1] -> i0++
                    ban0[i0] > ban1[i1] -> i1++
                    else -> {
                        uniqueCount--
                        i0++
                        i1++
                    }
                }
            val newBan = IntArray(uniqueCount)
            resId = 0
            i0 = 0
            i1 = 0
            while (i0 < ban0.size && i1 < ban1.size)
                newBan[resId++] = when {
                    ban0[i0] < ban1[i1] -> ban0[i0++]
                    ban0[i0] > ban1[i1] -> ban1[i1++]
                    else -> {
                        i0++
                        ban1[i1++]
                    }
                }
            while (i0 < ban0.size) newBan[resId++] = ban0[i0++]
            while (i1 < ban1.size) newBan[resId++] = ban1[i1++]
            for (p in newPart) bans[p] = newBan
        }

        return res
    }
}