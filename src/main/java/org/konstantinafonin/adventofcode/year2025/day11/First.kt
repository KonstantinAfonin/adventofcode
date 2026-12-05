package org.konstantinafonin.adventofcode.year2025.day11

import common.Resources

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day11/input.txt")

    val tangle = mutableMapOf<String, Set<String>>()
    
    for (line in input) {
        val (from, to) = parseInputLine(line)
        tangle[from] = to
    }

    println(tangle)

    var waveFront = tangle["you"]!!.associateWith { 1 }
    var numberOfPaths = 0
    
    while (waveFront.isNotEmpty()) {

        println(waveFront)
        val newWaveFront = mutableMapOf<String, Int>()

        for (waveElement in waveFront) {
            
            val leadsTo = tangle[waveElement.key]!!
            
            for (device in leadsTo) {
                if (device == "out") {
                    numberOfPaths += waveElement.value
                } else {
                    newWaveFront[device] = newWaveFront.getOrDefault(device, 0) + waveElement.value
                }
            }
        }

        waveFront = newWaveFront

    }

    println(numberOfPaths)
}