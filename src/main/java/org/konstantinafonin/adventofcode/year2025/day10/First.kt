package org.konstantinafonin.adventofcode.year2025.day10

import common.Resources
import java.util.*

private typealias IndicatorsCondition = List<Boolean>

fun main() {

    val input = Resources.readLines("adventofcode/year2025/day10/input.txt")

    var result = 0

    for (line in input) {
        val (targetCondition, wirings) = parseInputLine(line)
        println("$targetCondition $wirings")
        result += leastRequiredPushesForIndicatorsCondition(targetCondition, wirings)
    }

    println(result)
}

private fun parseInputLine(inputLine: String): Pair<IndicatorsCondition, List<Wiring>> {
    val groupValues = lineRegex.find(inputLine)!!.groupValues

    val targetIndicatorsConditionString = groupValues[1]
    val wirings = groupValues[2].toWirings()

    val targetIndicatorsCondition = mutableListOf<Boolean>()

    for (char in targetIndicatorsConditionString) {
        targetIndicatorsCondition.add(char == '#')
    }
    
    return targetIndicatorsCondition to wirings
}

fun leastRequiredPushesForIndicatorsCondition(targetIndicatorsCondition: IndicatorsCondition, wirings: List<Wiring>): Int {

    val reachedConditions = mutableMapOf<IndicatorsCondition, List<Wiring>>()

    reachedConditions[Collections.nCopies(targetIndicatorsCondition.size, false)] = Collections.emptyList()

    while (!reachedConditions.keys.contains(targetIndicatorsCondition)) {
        
        val newConditions = mutableMapOf<IndicatorsCondition, List<Wiring>>()
        
        for (reachedCondition in reachedConditions.keys) {
            for (wiring in wirings) {
                val newCondition = reachedCondition.push(wiring)
                if (!reachedConditions.containsKey(newCondition)) {
                    val pushesForReachedCondition = reachedConditions[reachedCondition]
                    
                    val newPushes = mutableListOf<Wiring>()
                    newPushes.addAll(pushesForReachedCondition!!)
                    newPushes.add(wiring)
                    newConditions[newCondition] = newPushes
                }
            }
        }
        
        reachedConditions.putAll(newConditions)
    }

    val wirings = reachedConditions[targetIndicatorsCondition]!!
    println(wirings)
    return wirings.size
}

fun IndicatorsCondition.push(wiring: Wiring): IndicatorsCondition {

    val newCondition = mutableListOf<Boolean>()
    newCondition.addAll(this)

    for (indicatorNumber in wiring) {
        newCondition[indicatorNumber] = newCondition[indicatorNumber] xor true
    }
    
    return newCondition
}