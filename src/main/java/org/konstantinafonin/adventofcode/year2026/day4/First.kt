package org.konstantinafonin.adventofcode.year2026.day4

import common.Resources

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day4/input.txt")

    var result = 0

    val beforeStart = System.currentTimeMillis()

    for ((index, line) in lines.withIndex()) {
        val minCostOfPrint = line.minCostOfPrint()
        result += minCostOfPrint
        println("looking at $line at $index, where min cost of print is $minCostOfPrint")
    }

    val afterEnd = System.currentTimeMillis()

    println(result)

    println("time taken: ${(afterEnd - beforeStart) / 1000}")
}

fun String.canConsistOfPattern(pattern: String): Boolean {
    if (pattern.length > length) {
        return false
    }
    
    var currentPattern = pattern.toCharArray()
    var startFrom = 0
    
    while (startFrom < length) {
        
        for (i in pattern.indices) {
            val positionInThis = startFrom + i
            
            if (positionInThis > this.length - 1) break
            
            if (this[positionInThis] == ILLEGIBLE) {
                continue
            } else if (currentPattern[i] == ILLEGIBLE) {
                currentPattern[i] = this[positionInThis]
                //println("pattern changed to ${String(currentPattern)}")
            } else if (currentPattern[i] != this[positionInThis]) {
                return false
            }
        }
        startFrom += currentPattern.size
    }
    
    return true
}

