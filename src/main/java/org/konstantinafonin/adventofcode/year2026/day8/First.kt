package org.konstantinafonin.adventofcode.year2026.day8

fun main() {
    val seed = "hqrnpjkg"
    val passwordStart = 1244
    val passwordLength = 16
    
    var current = seed
    var n = 1
    
    while (current.length < passwordStart + passwordLength) {
        current = current.step(n++)
    }

    println(current)
    println("PASSWORD: ${current.substring(passwordStart - 1, passwordStart - 1 + passwordLength)}")
}

fun String.step(n: Int): String {
    val startIndex = n - 1
    return this + this.substring(startIndex, startIndex + n).reversed()
}