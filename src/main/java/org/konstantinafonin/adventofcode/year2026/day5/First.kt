package org.konstantinafonin.adventofcode.year2026.day5

import common.Resources

const val MAX_SEQUENCE_LENGTH = 3

fun main() {
    val input = Resources.readLines("adventofcode/year2026/day5/input.txt")[0]
    val buttonFunctions = input.buttonLabels().map { it.toButtonFunction() }

    val result = mutableSetOf<Long>()

    listOf<ButtonFunction>().checkSequencesFromHere(buttonFunctions, result)

    println(result.sum())
}

private fun List<ButtonFunction>.checkSequencesFromHere(availableFunctions: List<ButtonFunction>, resultSet: MutableSet<Long>) {
    for (buttonFunction in availableFunctions) {
        val newSequence = (this + buttonFunction)
        resultSet.add(newSequence.result())
        if (newSequence.size < MAX_SEQUENCE_LENGTH) {
            newSequence.checkSequencesFromHere(availableFunctions, resultSet)
        }
    }
}