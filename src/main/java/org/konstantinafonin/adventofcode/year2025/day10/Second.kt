package org.konstantinafonin.adventofcode.year2025.day10

import common.Resources
import java.util.*
import kotlin.math.min

private typealias JoltageCondition = List<Int>

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day10/test_input.txt")

    var result = 0

    for (line in input) {
        val (targetCondition, wirings) = parseInputLine(line)
        println("targetCondition $targetCondition wirings $wirings")
        result += leastRequiredPushesForJoltageCondition(targetCondition, wirings)
    }

    println(result)
}

fun leastRequiredPushesForJoltageCondition(targetJoltageCondition: JoltageCondition, wirings: List<Wiring>): Int {
    var reachedConditions = mutableMapOf<JoltageCondition, Int>()

    reachedConditions[Collections.nCopies(targetJoltageCondition.size, 0)] = 0
    
    for (i in 0 until targetJoltageCondition.size) {
        reachedConditions = getAllConditionsForFullJoltage(targetJoltageCondition, i, wirings, reachedConditions)
        //println(reachedConditions)
        if (reachedConditions.keys.contains(targetJoltageCondition)) {
            return reachedConditions[targetJoltageCondition]!!
        }
    }

    return reachedConditions[targetJoltageCondition]!!
}

private fun getAllConditionsForFullJoltage(targetJoltageCondition: JoltageCondition, joltageIndex: Int, wirings: List<Wiring>, previouslyReachedConditions: Map<JoltageCondition, Int>): MutableMap<JoltageCondition, Int> {
    
    val result = mutableMapOf<JoltageCondition, Int>()
    
    val wiringsToUse = wirings.filter { wiring -> wiring.contains(joltageIndex) }

    println("wirings to use $wiringsToUse")
    
    var currentGeneration = mutableMapOf<JoltageCondition, Int>()
    currentGeneration.putAll(previouslyReachedConditions)

    do {
        
        val filteredCurrentGeneration = mutableMapOf<JoltageCondition, Int>()
        
        for (joltageCondition in currentGeneration.keys) {
            if (joltageCondition[joltageIndex] == targetJoltageCondition[joltageIndex]) {
                result[joltageCondition] = min(currentGeneration[joltageCondition]!!, result.getOrDefault(joltageCondition, Int.MAX_VALUE))
            } else {
                filteredCurrentGeneration[joltageCondition] = currentGeneration[joltageCondition]!!
            }
        }
        
        val nextGeneration = mutableMapOf<JoltageCondition, Int>()
        
        for (intermediateCondition in filteredCurrentGeneration.keys) {
            for (wiringsToUse in wiringsToUse) {
                val candidate = intermediateCondition.push(wiringsToUse)
                if (candidate.isValidCondition(targetJoltageCondition)) {
                    nextGeneration[candidate] = filteredCurrentGeneration[intermediateCondition]!! + 1
                }
            }
        }
        
        currentGeneration = nextGeneration
        
    } while (filteredCurrentGeneration.isNotEmpty())
    
    println(result)
    
    return result
}

private fun JoltageCondition.push(wiring: Wiring): JoltageCondition {
    val newCondition = mutableListOf<Int>()
    newCondition.addAll(this)

    for (joltageIndex in wiring) {
        newCondition[joltageIndex] = newCondition[joltageIndex] + 1
    }

    return newCondition

}

private fun JoltageCondition.isValidCondition(targetJoltageCondition: JoltageCondition): Boolean {
    for (i in 0 until this.size) {
        if (this[i] > targetJoltageCondition[i]) {
            return false
        }
    }
    
    return true
}

private fun parseInputLine(inputLine: String): Pair<JoltageCondition, List<Wiring>> {
    val groupValues = lineRegex.find(inputLine)!!.groupValues

    val targetJoltageCondition = groupValues[4].toJoltageCondition()

    val wirings = groupValues[2].toWirings()

    return targetJoltageCondition to wirings
}

private fun String.toJoltageCondition(): JoltageCondition {
    return this.trim().split(",").map { it.toInt() }
}