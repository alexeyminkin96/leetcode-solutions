package problems.p1203

/**
 * **LeetCode Performance:**
 * - Runtime: `28 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `64.40 MB` (Beats `100.00%` of Kotlin submissions)
 *
 * **Complexity:**
 * - Time: `O(n+m+sum(b))`
 * - Space: `O(n+m+sum(b))`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/solutions/8633106/kotlin-onk-28ms-onk-primitives-only-by-a-zfkh)
 */
class SolutionImpl3 : Solution {
    override fun sortItems(n: Int, m: Int, group: IntArray, beforeItems: List<List<Int>>): IntArray {
        val bigM = findBigM(m, group)

        val righterGroupsStart = IntArray(bigM + 1)
        val lefterGroupsCount = IntArray(bigM)
        val righterGroups = findRighterGroups(group, beforeItems, righterGroupsStart, lefterGroupsCount)
        val noLefterGroupsQueue = noLefterQueue(lefterGroupsCount)

        val groupItemCount = IntArray(bigM)
        for (gr in group) groupItemCount[gr]++

        val groupStarts = IntArray(bigM)
        var gsIdx = 0
        while (noLefterGroupsQueue.isNotEmpty()) {
            val gr = noLefterGroupsQueue.poll()
            groupStarts[gr] = gsIdx
            gsIdx += groupItemCount[gr]
            for (j in righterGroupsStart[gr] until righterGroupsStart[gr + 1])
                if (--lefterGroupsCount[righterGroups[j]] == 0) noLefterGroupsQueue.add(righterGroups[j])
        }
        if (noLefterGroupsQueue.r() != bigM) return intArrayOf()

        val righterItemsStart = IntArray(n + 1)
        val lefterItemsCount = IntArray(n)
        val righterItems = findRighterItems(group, beforeItems, righterItemsStart, lefterItemsCount)
        val noLefterItemsQueue = noLefterQueue(lefterItemsCount)

        val res = IntArray(n)
        while (noLefterItemsQueue.isNotEmpty()) {
            val item = noLefterItemsQueue.poll()
            res[groupStarts[group[item]]++] = item
            for (j in righterItemsStart[item] until righterItemsStart[item + 1])
                if (--lefterItemsCount[righterItems[j]] == 0) noLefterItemsQueue.add(righterItems[j])
        }

        if (noLefterItemsQueue.r() != n) return intArrayOf()
        return res
    }

    private fun findBigM(m: Int, group: IntArray): Int {
        var bigM = m
        for (i in 0 until group.size)
            if (group[i] == -1) group[i] = bigM++
        return bigM
    }

    private fun findRighterGroups(
        group: IntArray,
        beforeItems: List<List<Int>>,
        righterGroupsStart: IntArray,
        lefterGroupsCount: IntArray
    ): IntArray {
        for (i in 0 until group.size)
            for (before in beforeItems[i])
                if (group[i] != group[before]) righterGroupsStart[group[before]]++

        for (i in 1 until righterGroupsStart.size)
            righterGroupsStart[i] += righterGroupsStart[i - 1]

        val righterGroups = IntArray(righterGroupsStart[righterGroupsStart.size - 1])

        for (i in 0 until group.size)
            for (before in beforeItems[i])
                if (group[i] != group[before]) {
                    righterGroups[--righterGroupsStart[group[before]]] = group[i]
                    lefterGroupsCount[group[i]]++
                }

        return righterGroups
    }

    private fun findRighterItems(
        group: IntArray,
        beforeItems: List<List<Int>>,
        righterItemsStart: IntArray,
        lefterItemsCount: IntArray
    ): IntArray {
        for (i in 0 until group.size)
            for (before in beforeItems[i])
                if (group[i] == group[before]) righterItemsStart[before]++

        for (i in 1 until righterItemsStart.size)
            righterItemsStart[i] += righterItemsStart[i - 1]

        val righterItems = IntArray(righterItemsStart[righterItemsStart.size - 1])

        for (i in 0 until group.size)
            for (before in beforeItems[i])
                if (group[i] == group[before]) {
                    righterItems[--righterItemsStart[before]] = i
                    lefterItemsCount[i]++
                }

        return righterItems
    }

    private fun noLefterQueue(array: IntArray): QueueInt {
        val queue = QueueInt(array.size)
        for (i in 0 until array.size)
            if (array[i] == 0) queue.add(i)
        return queue
    }

    private class QueueInt(n: Int) {
        private val array = IntArray(n)
        private var r = 0
        private var l = 0

        fun add(num: Int) {
            array[r++] = num
        }

        fun poll(): Int = array[l++]
        fun isNotEmpty(): Boolean = l != r
        fun r(): Int = r
    }
}