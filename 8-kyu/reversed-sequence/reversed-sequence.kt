fun reverseSeq(n: Int): List<Int> {
  val res = mutableListOf<Int>()
  
  for (num in n downTo 1) {
      res.add(num)
  }
  return res.toList()
}