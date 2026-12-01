package problems.p1201

class SolutionImpl1 : Solution {
    override fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
        val lcmAB = lcm(a.toLong(), b.toLong())
        val lcmBC = lcm(b.toLong(), c.toLong())
        val lcmAC = lcm(a.toLong(), c.toLong())
        val lcmABC = lcm(lcmAB, c.toLong())

        var l = n.toLong()
        var r = 2_000_000_000L

        while (l < r) {
            val mid = (l + r) shr 1
            val sum = mid / a + mid / b + mid / c - mid / lcmAB - mid / lcmBC - mid / lcmAC + mid / lcmABC
            if (sum < n) l = mid + 1
            else r = mid
        }
        return l.toInt()
    }

    private fun lcm(a: Long, b: Long): Long {
        return a * b / gcd(a, b)
    }

    private fun gcd(a: Long, b: Long): Long {
        var a = a
        var b = b
        while (b != 0L) {
            val rem = a % b
            a = b
            b = rem
        }
        return a
    }
}