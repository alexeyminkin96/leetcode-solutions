package problems.p1203

class SolutionImpl2 : Solution {
    override fun sortItems(n: Int, m: Int, group: IntArray, beforeItems: List<List<Int>>): IntArray {
        var bigM = m
        for (i in 0 until n)
            if (group[i] == -1) group[i] = bigM++

        var noLefterGroups = HashSet<Int>()
        val lefterGroupsCount = IntArray(bigM)
        val righterGroups = Array(bigM) { HashSet<Int>() }

        val groupItemCount = IntArray(bigM)
        val noLefterItems = Array(bigM) { HashSet<Int>() }
        val lefterItemsCount = IntArray(n)
        val righterItems = Array(n) { HashSet<Int>() }

        for (i in 0 until n) {
            groupItemCount[group[i]]++
            for (before in beforeItems[i]) {
                if (group[i] != group[before]) {
                    if (righterGroups[group[before]].add(group[i]))
                        lefterGroupsCount[group[i]]++
                } else {
                    if (righterItems[before].add(i))
                        lefterItemsCount[i]++
                }
            }
        }

        for (i in 0 until bigM)
            if (lefterGroupsCount[i] == 0) noLefterGroups.add(i)
        for (i in 0 until n)
            if (lefterItemsCount[i] == 0) noLefterItems[group[i]].add(i)

        val res = IntArray(n)
        var resId = 0

        var nextNoLefterGroups = HashSet<Int>()
        var nextNoLefterItems = HashSet<Int>()

        while (!noLefterGroups.isEmpty()) {
            for (gr in noLefterGroups) {
                for (righter in righterGroups[gr])
                    if (--lefterGroupsCount[righter] == 0) nextNoLefterGroups.add(righter)

                var items = groupItemCount[gr]
                var noLefterItem = noLefterItems[gr]
                while (!noLefterItem.isEmpty()) {
                    for (item in noLefterItem) {
                        items--
                        res[resId++] = item
                        for (righter in righterItems[item])
                            if (--lefterItemsCount[righter] == 0) nextNoLefterItems.add(righter)
                    }
                    val t = noLefterItem
                    noLefterItem = nextNoLefterItems
                    nextNoLefterItems = t
                    nextNoLefterItems.clear()
                }
                if (items != 0) return intArrayOf()
            }
            val t = noLefterGroups
            noLefterGroups = nextNoLefterGroups
            nextNoLefterGroups = t
            nextNoLefterGroups.clear()
        }
        if (resId != n) return intArrayOf()

        return res
    }
}