package org.konstantinafonin.adventofcode.year2025.day7

import common.Resources

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day7/input.txt")

    val raysWave = mutableMapOf<Int, Long>()

    for (line in input) {

        for ((index, char) in line.withIndex()) {
            when (char) {
                'S' -> {
                    raysWave[index] = 1
                }
                '^' -> {
                    if (raysWave.contains(index)) {
                        val parallelRaysInVertical = raysWave.remove(index)!!
                        raysWave[index - 1] = raysWave.getOrDefault(index - 1, 0) + parallelRaysInVertical
                        raysWave[index + 1] = raysWave.getOrDefault(index + 1, 0) + parallelRaysInVertical
                    }
                }
            }
        }
    }
    
    println(raysWave.values.sum())

    println(raysWave)
    println(raysWave.size)
}