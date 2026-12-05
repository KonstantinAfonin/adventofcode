package org.konstantinafonin.adventofcode.year2025.day7

import common.Resources

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day7/input.txt")
    
    val waveFront = mutableSetOf<Int>()
    
    var splitted = 0
    
    for (line in input) {
        
        for ((index, char) in line.withIndex()) {
            when (char) {
                'S' -> {
                    waveFront.add(index)
                }
                '^' -> {
                    if (waveFront.contains(index)) {
                        waveFront.remove(index)
                        waveFront.add(index - 1)
                        waveFront.add(index + 1)
                        splitted++
                    }
                }
            }
        }
    }

    println(waveFront)
    println(waveFront.size)
    println(splitted)
}