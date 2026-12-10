package problems.p2295

class SolutionImpl1 : Solution {
    override fun arrayChange(nums: IntArray, operations: Array<IntArray>): IntArray {
        val numToIdx = IntArray(1_000_001)
        for (i in 0 until nums.size) numToIdx[nums[i]] = i
        for (operation in operations) {
            val i = numToIdx[operation[0]]
            numToIdx[operation[1]] = i
            nums[i] = operation[1]
        }
        return nums
    }
}