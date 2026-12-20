package problems.p2104

class SolutionImpl2 : Solution {
    override fun subArrayRanges(nums: IntArray): Long {
        val n = nums.size

        var maxs = 0L
        var mins = 0L
        var stIdx = 1
        val stInds = IntArray(n + 1)
        stInds[0] = -1
        val stNums = IntArray(n + 1)
        stNums[0] = Int.MAX_VALUE

        for (i in 0 until n) {
            val num = nums[i]
            while (num > stNums[stIdx - 1])
                maxs += stNums[--stIdx].toLong() * (stInds[stIdx] - stInds[stIdx - 1]) * (i - stInds[stIdx])
            stNums[stIdx] = num
            stInds[stIdx++] = i
        }
        while (stIdx > 1)
            maxs += stNums[--stIdx].toLong() * (stInds[stIdx] - stInds[stIdx - 1]) * (n - stInds[stIdx])

        stNums[0] = Int.MIN_VALUE

        for (i in 0 until n) {
            val num = nums[i]
            while (num <= stNums[stIdx - 1])
                mins += stNums[--stIdx].toLong() * (stInds[stIdx] - stInds[stIdx - 1]) * (i - stInds[stIdx])
            stNums[stIdx] = num
            stInds[stIdx++] = i
        }
        while (stIdx > 1)
            mins += stNums[--stIdx].toLong() * (stInds[stIdx] - stInds[stIdx - 1]) * (n - stInds[stIdx])

        return maxs - mins
    }
}