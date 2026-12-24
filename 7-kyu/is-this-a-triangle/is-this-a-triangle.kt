fun isTriangle(a: Int, b: Int, c: Int): Boolean {
    if (a <= 0 || b <= 0 || c <= 0) return false
​
    return a + b > c && a + c > b && b + c > a
}
​