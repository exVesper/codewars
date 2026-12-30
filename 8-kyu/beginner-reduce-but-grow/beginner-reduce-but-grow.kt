package reducebutgrow
​
fun grow(arr: IntArray): Int = arr.reduce{acc, el -> acc * el}