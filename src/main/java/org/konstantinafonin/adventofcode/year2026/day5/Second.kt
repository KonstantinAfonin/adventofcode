package org.konstantinafonin.adventofcode.year2026.day5

import common.Resources

private const val MAX_NUMBER_LENGTH = 4

fun main() {
    val input = Resources.readLines("adventofcode/year2026/day5/input.txt")[0]
    val buttonFunctions = input.buttonLabels().map { it.toButtonFunction() }

    val result = mutableSetOf<Long>()

    val before = System.currentTimeMillis()
    listOf<ButtonFunction>().checkSequencesFromHere(buttonFunctions, result)
    println(result.sum())
    val after = System.currentTimeMillis()

    println((after - before))
}

private fun List<ButtonFunction>.checkSequencesFromHere(availableFunctions: List<ButtonFunction>, resultSet: MutableSet<Long>) {
    for (buttonFunction in availableFunctions) {
        val newSequence = (this + buttonFunction)
        val sequenceResult = newSequence.result()
        if (!resultSet.contains(sequenceResult) && sequenceResult.toString().length <= MAX_NUMBER_LENGTH) {
            resultSet.add(sequenceResult)
            newSequence.checkSequencesFromHere(availableFunctions, resultSet)
        }
    }
}