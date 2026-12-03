package problems.p1203

class SolutionImpl1 : Solution {
    override fun sortItems(n: Int, m: Int, group: IntArray, beforeItems: List<List<Int>>): IntArray {
        var bigM = m
        for (i in 0 until n)
            if (group[i] == -1) group[i] = bigM++

        var noLefterGroups = HashSet<Int>()
        val lefterGroups = Array(bigM) { HashSet<Int>() }
        val righterGroups = Array(bigM) { HashSet<Int>() }

        val groupToItems = Array(bigM) { HashSet<Int>() }
        val noLefterItems = Array(bigM) { HashSet<Int>() }
        val lefterItems = Array(n) { HashSet<Int>() }
        val righterItems = Array(n) { HashSet<Int>() }

        for (i in 0 until n) {
            groupToItems[group[i]].add(i)
            for (before in beforeItems[i]) {
                if (group[i] != group[before]) {
                    lefterGroups[group[i]].add(group[before])
                    righterGroups[group[before]].add(group[i])
                } else {
                    lefterItems[i].add(before)
                    righterItems[before].add(i)
                }
            }
        }

        for (i in 0 until bigM)
            if (lefterGroups[i].isEmpty()) noLefterGroups.add(i)
        for (i in 0 until n)
            if (lefterItems[i].isEmpty()) noLefterItems[group[i]].add(i)


        val res = IntArray(n)
        var resId = 0

        while (noLefterGroups.isNotEmpty()) {
            val newZero = HashSet<Int>()
            for (gr in noLefterGroups) {
                for (righter in righterGroups[gr]) {
                    lefterGroups[righter].remove(gr)
                    if (lefterGroups[righter].isEmpty())
                        newZero.add(righter)
                }

                val items = groupToItems[gr]
                var noLefterItem = noLefterItems[gr]
                while (!noLefterItem.isEmpty()) {
                    val newZeroLefterItem = HashSet<Int>()
                    for (item in noLefterItem) {
                        items.remove(item)
                        res[resId++] = item
                        for (righter in righterItems[item]) {
                            lefterItems[righter].remove(item)
                            if (lefterItems[righter].isEmpty())
                                newZeroLefterItem.add(righter)
                        }
                    }
                    noLefterItem = newZeroLefterItem
                }
                if (!items.isEmpty()) return intArrayOf()
            }
            noLefterGroups = newZero
        }
        if (resId != n) return intArrayOf()

        return res
    }
}