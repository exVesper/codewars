package catmouse
​
fun catMouse(s: String): String {
  val cut = s.substring(1, s.length - 1)
  
  if (cut.length > 3) {
      return "Escaped!"
  }else {
      return "Caught!"
  }
}