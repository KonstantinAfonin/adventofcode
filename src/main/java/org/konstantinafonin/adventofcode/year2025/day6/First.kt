package org.konstantinafonin.adventofcode.year2025.day6

import common.Resources

private fun inputAsProblems(): List<Problem> {
    val input = Resources.readLines("adventofcode/year2025/day6/test_input.txt")

    val operationsAsStrings = input.last().splitToEntries()
    val problems = mutableListOf<Problem>()
    for (operation in operationsAsStrings) {
        problems.add(
            Problem(
                operation = if (operation == "+") Operation.ADD else Operation.MULTIPLY
            )
        )
    }

    for (i in 0..<input.lastIndex) {
        val entries = input[i].splitToEntries()

        for (j in 0..entries.lastIndex) {
            problems[j].numbers.add(entries[j])
        }
    }

    return problems
}

private fun String.splitToEntries(): List<String> {
    return this.trim().split("""\s+""".toRegex())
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