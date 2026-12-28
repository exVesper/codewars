fun isValidIp(string: String): Boolean {
    
    val values = string.split(".")
    
    if(values.size != 4) return false
    
    for(part in values) {
        
        if(part.isEmpty() || !part.all { it.isDigit() }) return false
        
        if(part.length > 1 && part.startsWith("0")) return false
        
        val num = part.toIntOrNull() ?: return false
        
        if(num !in 0..255) return false
    }
    return true
}