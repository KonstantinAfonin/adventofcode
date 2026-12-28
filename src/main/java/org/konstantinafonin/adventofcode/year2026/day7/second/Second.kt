package org.konstantinafonin.adventofcode.year2026.day7.second

import common.Coordinate
import common.Resources
import common.div
import org.konstantinafonin.adventofcode.year2026.day7.resolveWhateverPossible

fun main() {

    val lines = Resources.readLines("adventofcode/year2026/day7/input.txt").toSet()

    val resolutionResult = lines.resolveWhateverPossible()

    val systemOfEquations = resolutionResult.second.map { it.toEquation() }.toSet()

//    systemOfEquations.forEach { println(it) }
//    println(systemOfEquations.variables())
    
    val targetEquation = systemOfEquations.membersWith("X").first()

    println("X = ${targetEquation.tryResolveFurther(systemOfEquations - targetEquation)}")
}

fun Equation.tryResolveFurther(outstandingEquations: Set<Equation>): Coordinate? {
    val variablesApartX = this.variablesApartX()
    if (variablesApartX.isEmpty()) {
        return leftHandSide / rightHandSide["X"]!!
    } else {
        val firstVariable = variablesApartX.first()
        val equationsWithFirstVariable = outstandingEquations.membersWith(firstVariable)
        for (equation in equationsWithFirstVariable) {
            val prepared = prepareForSubtraction(firstVariable, equation, this)
            val result = (prepared.second + prepared.first).reduce()
            println("eliminated $firstVariable: $result")
            val resolvedCoordinate = result.tryResolveFurther(outstandingEquations - equation)
            if (resolvedCoordinate != null) {
                return resolvedCoordinate
            }
        }
    }
    return null
}

fun Equation.variablesApartX(): Set<String> = this.rightHandSide.keys - "X"