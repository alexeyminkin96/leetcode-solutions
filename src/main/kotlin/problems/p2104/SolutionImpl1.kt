package problems.p2104

class SolutionImpl1 : Solution {
    override fun subArrayRanges(nums: IntArray): Long {
        val n = nums.size
        var res = 0L
        for (i in 0 until n - 1) {
            var min = nums[i]
            var max = nums[i]
            for (j in i + 1 until n) {
                if (nums[j] < min) min = nums[j]
                else if (nums[j] > max) max = nums[j]
                res += max - min
            }
        }
        return res
    }
}