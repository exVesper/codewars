object Kata {
  fun digitize(n:Long):IntArray = n.toString().map {it.digitToInt()}.toIntArray().reversedArray()
}