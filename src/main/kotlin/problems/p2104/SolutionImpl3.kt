package problems.p2104

class SolutionImpl3 : Solution {
    override fun subArrayRanges(nums: IntArray): Long {
        val n = nums.size

        var maxs = 0L
        var mins = 0L
        val stInds = IntArray(n + 1)
        var stIdx = 0

        for (i in 0 until n) {
            val num = nums[i]
            while (stIdx > 0 && num > nums[stInds[stIdx - 1]])
                maxs += nums[stInds[--stIdx]].toLong() * (stInds[stIdx] - if (stIdx > 0) stInds[stIdx - 1] else -1) * (i - stInds[stIdx])
            stInds[stIdx++] = i
        }
        while (stIdx > 0)
            maxs += nums[stInds[--stIdx]].toLong() * (stInds[stIdx] - if (stIdx > 0) stInds[stIdx - 1] else -1) * (n - stInds[stIdx])

        for (i in 0 until n) {
            val num = nums[i]
            while (stIdx > 0 && num <= nums[stInds[stIdx - 1]])
                mins += nums[stInds[--stIdx]].toLong() * (stInds[stIdx] - if (stIdx > 0) stInds[stIdx - 1] else -1) * (i - stInds[stIdx])
            stInds[stIdx++] = i
        }
        while (stIdx > 0)
            mins += nums[stInds[--stIdx]].toLong() * (stInds[stIdx] - if (stIdx > 0) stInds[stIdx - 1] else -1) * (n - stInds[stIdx])

        return maxs - mins
    }
}