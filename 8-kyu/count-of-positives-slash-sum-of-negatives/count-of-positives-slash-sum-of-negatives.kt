fun countPositivesSumNegatives(input : Array<Int>?) : Array<Int> {
    
    if (input.isNullOrEmpty()) {
        return emptyArray()
    }
    
    val res: Array<Int> = arrayOf(0, 0)
    for(n in input) {
        if (n > 0) {
            res[0]++
        }else {
            res[1] += n
        }
    }
    return res
}