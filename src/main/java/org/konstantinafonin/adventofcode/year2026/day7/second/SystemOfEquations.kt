package org.konstantinafonin.adventofcode.year2026.day7.second

import org.apache.commons.math3.util.ArithmeticUtils.lcm
import kotlin.math.abs

fun Set<Equation>.variables(): Set<String> {
    val result = mutableSetOf<String>()
    this.forEach { (_, rightHandSide) -> result.addAll(rightHandSide.keys) }
    return result
}

fun Set<Equation>.membersWith(variable: String): Set<Equation> {
    val result = mutableSetOf<Equation>()

    this.forEach {
        val coefficient = it.rightHandSide[variable]
        if (coefficient != null) result.add(it)
    }

    return result
}


fun prepareForSubtraction(targetVariable: String, what: Equation, from: Equation): Pair<Equation, Equation> {
    val whatCoefficient = what.rightHandSide[targetVariable]!!
    val fromCoefficient = from.rightHandSide[targetVariable]!!
    val leastCommonMultiple = lcm(whatCoefficient, fromCoefficient)
    
    var whatMultiplier = abs(leastCommonMultiple / whatCoefficient)
    val fromMultiplier = abs(leastCommonMultiple / fromCoefficient)
    
    if (whatCoefficient * fromCoefficient > 0) {
        whatMultiplier = -whatMultiplier
    }
    
    return what * whatMultiplier to from * fromMultiplier
}
