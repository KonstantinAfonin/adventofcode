package org.konstantinafonin.adventofcode.year2025.day10

import common.Resources
import java.util.*

private typealias JoltageCondition = List<Int>

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day10/input.txt")

    var result = 0

    for (line in input) {
        val (targetCondition, wirings) = parseInputLine(line)
        println("$targetCondition $wirings")
        result += leastRequiredPushesForJoltageCondition(targetCondition, wirings)
    }

    println(result)
}

fun leastRequiredPushesForJoltageCondition(targetJoltageCondition: JoltageCondition, wirings: List<Wiring>): Int {
    var reachedConditions = mutableMapOf<JoltageCondition, Int>()

    reachedConditions[Collections.nCopies(targetJoltageCondition.size, 0)] = 0

    
    while (!reachedConditions.keys.contains(targetJoltageCondition)) {
        
        println("keys size: ${reachedConditions.keys.size}, pushes size: ${reachedConditions[reachedConditions.keys.first()]}")
        
        val newConditions = mutableMapOf<JoltageCondition, Int>()
        
        for (reachedCondition in reachedConditions.keys) {
            for (wiring in wirings) {
                val newCondition = reachedCondition.push(wiring)

                if (!reachedConditions.containsKey(newCondition) && reachedCondition.isValidCondition(targetJoltageCondition)) {
                    val pushesForReachedCondition = reachedConditions[reachedCondition]
                    
                    newConditions[newCondition] = pushesForReachedCondition!! + 1
                }
            }
        }

        reachedConditions = newConditions
    }

    val wirings = reachedConditions[targetJoltageCondition]!!
    println(wirings)
    return wirings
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

            //println("invalid condition: $this")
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