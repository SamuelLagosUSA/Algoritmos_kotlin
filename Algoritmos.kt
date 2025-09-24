fun primo(n: Int): Boolean {
    if (n < 2) return false
    var i = 2
    while (i < n) {
        if (n % i == 0) return false
        i++
    }
    return true
}

fun mcd(a: Int, b: Int): Int {
    if (b == 0) return a
    return mcd(b, a % b)
}

fun factorial(n: Int): Int {
    if (n == 0) return 1
    return n * factorial(n - 1)
}

fun dfs(g: Array<IntArray>, v: BooleanArray, n: Int) {
    v[n] = true
    for (i in g[n].indices) {
        if (g[n][i] == 1 && !v[i]) {
            dfs(g, v, i)
        }
    }
}

fun main() {
    println(primo(5))
    println(mcd(12, 8))
    println(factorial(4))

    val g = arrayOf(
        intArrayOf(0, 1, 0),
        intArrayOf(1, 0, 1),
        intArrayOf(0, 1, 0)
    )
    val v = BooleanArray(3)
    dfs(g, v, 0)
}
