package org.konstantinafonin.adventofcode.year2025.day6

import common.Resources
import kotlin.math.max

private fun String.splitOperationsToEntries(): List<String> {
    return this.trim().split("""\s+""".toRegex())
}

private fun inputAsProblems(): List<Problem> {
    val input = Resources.readLines("adventofcode/year2025/day6/input.txt")

    val operations =
        input.last().splitOperationsToEntries().map { if (it == "+") Operation.ADD else Operation.MULTIPLY }

    val problems = mutableListOf<Problem>()

    var currentProblemIndex = 0
    var currentProblem = Problem(operation = operations[currentProblemIndex])
    var value : StringBuffer = StringBuffer()

    for (x in 0 until input[0].length) {
        value = StringBuffer()
        for (y in 0 until input.size - 1) {
            value.append(input[y][x])
        }

        val valueString = value.toString().trim()

        if (valueString.isEmpty()) {
            problems.add(currentProblem)
            currentProblemIndex++
            currentProblem = Problem(operation = operations[currentProblemIndex])
        } else {
            currentProblem.numbers.add(valueString)
        }
    }

    problems.add(currentProblem)

    return problems
}

fun main() {

    val problems = inputAsProblems()

    var result: Long = 0

    for (problem in problems) {
        result += problem.calculate()
    }

    println(problems)
    println(result)
}