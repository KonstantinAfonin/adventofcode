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
        println(reachedConditions)
        if (reachedConditions.keys.contains(targetJoltageCondition)) {
            return reachedConditions[targetJoltageCondition]!!
        }
    }

    return reachedConditions[targetJoltageCondition]!!
}

private fun getAllConditionsForFullJoltage(
    targetJoltageCondition: JoltageCondition,
    joltageIndex: Int,
    wirings: List<Wiring>,
    previouslyReachedConditions: Map<JoltageCondition, Int>
): MutableMap<JoltageCondition, Int> {
    val joltageValue = targetJoltageCondition[joltageIndex]

    val wiringsToUse = wirings.filter { wiring -> wiring.contains(joltageIndex) }

    println("wirings to use: $wiringsToUse")
    
    val filteredPreviouslyReachedConditions = mutableMapOf<JoltageCondition, Int>()

    val collector = mutableMapOf<JoltageCondition, Int>()

    for (previouslyReachedCondition in previouslyReachedConditions) {
        if (previouslyReachedCondition.key[joltageIndex] == targetJoltageCondition[joltageIndex]) {
            collector[previouslyReachedCondition.key] = previouslyReachedCondition.value
        } else {
            filteredPreviouslyReachedConditions[previouslyReachedCondition.key] = previouslyReachedCondition.value
        }
    }

    tryAllCombinationsForMultiplier(
        joltageIndex,
        targetJoltageCondition,
        joltageValue,
        wiringsToUse,
        mapOf(),
        previouslyReachedConditions,
        collector
    )

    return collector
}

private fun tryAllCombinationsForMultiplier(
    joltageIndex: Int,
    targetJoltageCondition: JoltageCondition,
    remainingJoltageValue: Int,
    wiringsToTry: List<Wiring>,
    combination: Map<Wiring, Int>,
    previouslyReachedConditions: Map<JoltageCondition, Int>,
    collector: MutableMap<JoltageCondition, Int>
) {
    val currentWiring = wiringsToTry.first()

    val remainingWirings = wiringsToTry.toMutableList()
    remainingWirings.remove(currentWiring)

    if (remainingWirings.isEmpty()) {
        for (i in 0 .. remainingJoltageValue) {
            val currentCombination = combination.toMutableMap()
            currentCombination[currentWiring] = i

            println("current combination: $currentCombination")
            
            for (previouslyReachedCondition in previouslyReachedConditions.keys) {
                val newCondition = previouslyReachedCondition.push(currentCombination)
                if (newCondition.isValidCondition(targetJoltageCondition) && newCondition[joltageIndex] == targetJoltageCondition[joltageIndex]) {
                    val newPushNumber = previouslyReachedConditions[previouslyReachedCondition]!! + currentCombination.values.sum()
                    collector[newCondition] = min(newPushNumber, collector.getOrDefault(newCondition, Int.MAX_VALUE))
                }
            }
        }
    } else {
        for (i in 0..remainingJoltageValue) {
            val currentCombination = combination.toMutableMap()
            currentCombination[currentWiring] = i

            tryAllCombinationsForMultiplier(
                joltageIndex,
                targetJoltageCondition,
                remainingJoltageValue - i,
                remainingWirings,
                currentCombination,
                previouslyReachedConditions,
                collector
            )
        }
    }
}

private fun JoltageCondition.push(combination: Map<Wiring, Int>): JoltageCondition {
    val newCondition = mutableListOf<Int>()
    newCondition.addAll(this)

    for (wiring in combination.keys) {
        val multiplier = combination[wiring]!!
        for (joltageIndex in wiring) {
            newCondition[joltageIndex] = newCondition[joltageIndex] + multiplier
        }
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