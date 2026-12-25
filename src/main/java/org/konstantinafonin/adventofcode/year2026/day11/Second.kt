package org.konstantinafonin.adventofcode.year2026.day11

fun main() {
    val instructions = readInstructions("adventofcode/year2026/day11/input.txt")

    var previousInputs = setOf(Range(2026L, 2026L))

    for (i in instructions.lastIndex downTo 0) {
        val instruction = instructions[i]

        val newInputs = mutableListOf<Range>()

        for (previousInput in previousInputs) {
            newInputs.addAll(instruction.inputsFor(previousInput))
        }

        previousInputs = mergeAll(newInputs.toSet())

//      previousInputs.size = 113356 at level #0
//      total size 195379483428990

        println("previousInputs.size = ${previousInputs.size} at level #$i")
        println("total size ${previousInputs.fold(0L) { acc, it -> acc + it.size() }}")
    }
}

fun Instruction.inputsFor(resultAcc: Range): List<Range> {
    val inputForExpression = if (accSign == Sign.PLUS) {
        resultAcc.shift(-term)
    } else {
        resultAcc.negate().shift(term)
    }

    if (condition == null) {
        return listOf(inputForExpression)
    } else {
        val result = mutableListOf<Range>()
        val notFulfils = condition.notFulfils(resultAcc)
        if (notFulfils != null) result.add(notFulfils)

        val fulfils = condition.fulfils(inputForExpression)
        if (fulfils != null) result.add(fulfils)

        return result
    }
}