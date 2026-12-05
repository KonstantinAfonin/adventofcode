package org.konstantinafonin.adventofcode.year2025.day11

import common.Resources

data class PathsBatch(var hasBeenNowhere: Long, var hasBeenAtDac: Long, var hasBeenAtFft: Long, var hasBeenEverywhere: Long)

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day11/input.txt")
    
    val tangle = mutableMapOf<String, Set<String>>()
    
    for (line in input) {
        val (from, to) = parseInputLine(line)
        tangle[from] = to
    }

    var waveFront = tangle["svr"]!!.associateWith { PathsBatch(1, 0, 0, 0) }
    var numberOfPaths = 0L

    while (waveFront.isNotEmpty()) {
        val newWaveFront = mutableMapOf<String, PathsBatch>()

        for (waveElement in waveFront) {

            val leadsTo = tangle[waveElement.key]!!
            
            val pathsBatch = waveElement.value
            
            for (device in leadsTo) {
                
                val existingPathsBatchInNewWave = newWaveFront.getOrDefault(device, PathsBatch(0, 0, 0, 0))
                
                when (device) {
                    "out" -> {
                        numberOfPaths += pathsBatch.hasBeenEverywhere
                    }
                    "fft" -> {
                        existingPathsBatchInNewWave.hasBeenEverywhere += pathsBatch.hasBeenAtDac
                        existingPathsBatchInNewWave.hasBeenAtFft += pathsBatch.hasBeenNowhere
                        
                        newWaveFront[device] = existingPathsBatchInNewWave
                    }
                    "dac" -> {
                        existingPathsBatchInNewWave.hasBeenEverywhere += pathsBatch.hasBeenAtFft
                        existingPathsBatchInNewWave.hasBeenAtDac += pathsBatch.hasBeenNowhere
                        
                        newWaveFront[device] = existingPathsBatchInNewWave
                    }
                    else -> {
                        existingPathsBatchInNewWave.hasBeenNowhere += pathsBatch.hasBeenNowhere
                        existingPathsBatchInNewWave.hasBeenAtDac += pathsBatch.hasBeenAtDac
                        existingPathsBatchInNewWave.hasBeenAtFft += pathsBatch.hasBeenAtFft
                        existingPathsBatchInNewWave.hasBeenEverywhere += pathsBatch.hasBeenEverywhere
                        
                        newWaveFront[device] = existingPathsBatchInNewWave
                    }
                }
            }
        }

        waveFront = newWaveFront
    }
    
    println(numberOfPaths)
}