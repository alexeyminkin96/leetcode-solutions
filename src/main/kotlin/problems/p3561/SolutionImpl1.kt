package problems.p3561

class SolutionImpl1 : Solution {
    override fun resultingString(s: String): String {
        val s = s.toCharArray()
        var l = 0
        for (r in 1 until s.size)
            if (l < 0 || Math.abs(s[l] - s[r]) % 24 != 1) s[++l] = s[r] else l--
        return String(s, 0, l + 1)
    }
}