fun prevMultOfThree(n: Int): Int? {
    var num = n
    while (num > 0) {
        if (num % 3 == 0) {
            return num
        }
        num /= 10
    }
    return null
}
​