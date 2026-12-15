package org.konstantinafonin.adventofcode.year2026.day7.second

import common.Coordinate
import common.plus
import common.times
import org.apache.commons.math3.util.ArithmeticUtils.gcd
import org.konstantinafonin.adventofcode.year2026.day7.isBetween
import org.konstantinafonin.adventofcode.year2026.day7.isCoordinate
import org.konstantinafonin.adventofcode.year2026.day7.isFrom
import org.konstantinafonin.adventofcode.year2026.day7.toCoordinate
import org.konstantinafonin.adventofcode.year2026.day7.toTriple
import kotlin.math.abs

data class Equation(val leftHandSide: Coordinate, val rightHandSide: Map<String, Long>) {
    operator fun times(coefficient: Long): Equation {
        return Equation(leftHandSide * coefficient, rightHandSide.mapValues { it.value * coefficient })
    }

    operator fun plus(another: Equation): Equation {
        val resultRightHandSide = rightHandSide.sumWith(another.rightHandSide)
        return Equation(leftHandSide + another.leftHandSide, resultRightHandSide)
    }

    fun reduce(): Equation {
        val coefficients = mutableSetOf(leftHandSide.y, leftHandSide.x)
        rightHandSide.forEach { (_, coefficient) -> coefficients.add(coefficient) }

        var greatestCommonDivisor: Long? = null

        coefficients.forEach {
            greatestCommonDivisor = if (greatestCommonDivisor == null) {
                it
            } else {
                gcd(greatestCommonDivisor, it)
            }
        }

        return if (greatestCommonDivisor != null) {
            Equation(
                Coordinate(this.leftHandSide.y / greatestCommonDivisor, this.leftHandSide.x / greatestCommonDivisor),
                rightHandSide.mapValues { entry -> entry.value / greatestCommonDivisor }.filter { (_, value) -> value != 0L })
        } else {
            this
        }
    }

    override fun toString(): String {
        return "$leftHandSide = ${
            rightHandSide.entries.joinToString(separator = " ") {
                "${if (it.value > 0) "+" else "-"} ${
                    abs(
                        it.value
                    )
                } * ${it.key}"
            }
        }"
    }
}

fun String.toEquation(): Equation {
    val triple = this.toTriple()

    if (isFrom()) {
        return Equation(triple.second.toCoordinate(), mapOf(triple.first to 1, triple.third to -1))
    } else if (isBetween()) {
        var leftHandSide = Coordinate(0, 0)
        var rightHandSide: MutableMap<String, Long> = mutableMapOf()

        if (triple.first.isCoordinate()) {
            leftHandSide = triple.first.toCoordinate() * 2
            rightHandSide = mutableMapOf(triple.second to 1, triple.third to 1)
        } else {
            rightHandSide[triple.first] = 2

            sequenceOf(triple.second, triple.third).forEach {
                if (it.isCoordinate()) {
                    leftHandSide += it.toCoordinate() * 1
                } else {
                    rightHandSide[it] = -1
                }
            }
        }

        return Equation(leftHandSide, rightHandSide)
    } else {
        throw RuntimeException("can't process $this")
    }
}

fun Map<String, Long>.sumWith(another: Map<String, Long>): MutableMap<String, Long> {
    val resultRightHandSide = mutableMapOf<String, Long>()

    for ((key, value) in this) {
        resultRightHandSide[key] = value + (another[key] ?: 0)
    }

    for ((anotherKey, anotherValue) in another) {
        if (this[anotherKey] == null) {
            resultRightHandSide[anotherKey] = anotherValue
        }
    }
    return resultRightHandSide
}