package org.konstantinafonin.adventofcode.year2026.day11

fun main() {
    val instructions = readInstructions("adventofcode/year2026/day11/input.txt")

    val initialAcc = 2026L
    val result = instructions.fold(initialAcc) { acc, instruction -> instruction.result(acc) }

    println(result)
}

fun Instruction.result(inputAcc: Long): Long {
    val performOperation =
        condition == null || condition.fulfils(inputAcc)

    return if (performOperation) {
        inputAcc * accSign.coefficient + term
    } else {
        inputAcc
    }
}