package problems.p1357

/**
 * **LeetCode Performance**
 * - Runtime: `168 ms` (Beats `100.00%` of Kotlin submissions)
 * - Memory: `108.44 MB` (Beats `83.33%` of Kotlin submissions)
 *
 * **Complexity**
 * - Time: `O(n)`
 * - Space: `O(1)`
 *
 * **Notes:**
 * - [Full explanation](https://leetcode.com/problems/apply-discount-every-n-orders/solutions/8629628/kotlin-on-168ms-o1-by-alexeyminkin-newp)
 */
class SolutionImpl1(private val n: Int, private val discount: Int, products: IntArray, prices: IntArray) : Solution {
    private var count = 0
    private val productToPrices = IntArray(201)

    init {
        for (i in 0 until products.size)
            productToPrices[products[i]] = prices[i]
    }

    override fun getBill(product: IntArray, amount: IntArray): Double {
        var sum = 0.0
        for (i in 0 until product.size)
            sum += productToPrices[product[i]] * amount[i]
        if (++count == n) {
            count = 0
            sum -= sum * discount / 100
        }
        return sum
    }
}