package org.konstantinafonin.adventofcode.year2025.day10.second

import common.Resources
import org.konstantinafonin.adventofcode.year2025.day10.*

fun main() {

    val input = Resources.readLines("adventofcode/year2025/day10/input.txt")

    val beginning = System.currentTimeMillis()
    
    var result = 0L

    for (line in input) {
        val (targetJoltage, wirings) = parseInputLine(line)

        val wiringsMatrix = toAugmentedMatrix(wirings, targetJoltage)

        wiringsMatrix.toReducedRowEchelonForm()

        val equations = mutableListOf<Equation>()
        val freeIndices = mutableSetOf<Int>()

        for (i in 0 until wiringsMatrix.size) {
            if (!wiringsMatrix[i].all { it == 0L }) {
                val equation = Equation(wiringsMatrix, i)
                equations.add(equation)
                freeIndices.addAll(equation.getFreeIndexes())
            }
        }
        val freeIndicesToMax = freeIndices.associateWith { index -> wirings[index].getMaxValue(targetJoltage) }

        val minSum = getMinSumOfVariables(equations, mapOf(), freeIndicesToMax)

        result += minSum!!

    }

    val end = System.currentTimeMillis()
    
    println("result is $result, calculation took ${end - beginning} ms")
}

private fun getMinSumOfVariables(
    equations: List<Equation>,
    freeVariablesCombinedSoFar: Map<Int, Long>,
    freeVariablesToMax: Map<Int, Int>
): Long? {
    if (freeVariablesToMax.isEmpty()) {
        val result = sumOfVariables(equations, freeVariablesCombinedSoFar)
        return result
    } else {
        val firstFreeVariableIndex = freeVariablesToMax.keys.first()
        val firstFreeVariableMax = freeVariablesToMax[firstFreeVariableIndex]!!

        val freeVariablesToPassFurther = freeVariablesToMax.toMutableMap()
        freeVariablesToPassFurther.remove(firstFreeVariableIndex)

        var result = Long.MAX_VALUE

        for (firstFreeVariableValue in 0..firstFreeVariableMax) {
            val freeVariablesCombination = freeVariablesCombinedSoFar.toMutableMap()
            freeVariablesCombination[firstFreeVariableIndex] = firstFreeVariableValue.toLong()

            val minSum = getMinSumOfVariables(equations, freeVariablesCombination, freeVariablesToPassFurther)

            if (minSum != null && minSum < result) {
                result = minSum
            }
        }

        return result
    }
}

private fun sumOfVariables(equations: List<Equation>, freeVariables: Map<Int, Long>): Long? {
    var result = freeVariables.values.sum()

    for (equation in equations) {
        val equationSolution = equation.calculate(freeVariables)

        if (equationSolution == null || equationSolution < 0) {
            return null
        } else {
            result += equationSolution
        }
    }

    return result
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