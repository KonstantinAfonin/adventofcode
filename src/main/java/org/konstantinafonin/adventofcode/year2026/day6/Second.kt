package org.konstantinafonin.adventofcode.year2026.day6

import common.*
import kotlin.math.abs

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day6/input.txt")
    val grid = grid(lines)

    val matrix = grid.toMatrix()

    val matrixOf1 = matrix.coordinateOf("1")!!
    val matrixOf2 = matrix.coordinateOf("2")!!
    val matrixOf3 = matrix.coordinateOf("3")!!
    val matrixOf2026 = matrix.coordinateOf("2026")!!

    val matrixShiftTo1 = matrixOf2026 - matrixOf1
    val matrixShiftTo2 = matrixOf2026 - matrixOf2
    val matrixShiftTo3 = matrixOf2026 - matrixOf3
    
    val externalOf1 = Coordinate(47, 30)
    val externalOf2 = Coordinate(29, 59)
    val externalOf3 = Coordinate(56, 35)
    
    val allCombinationsOf1 = matrixShiftTo1.allCombinations().map { it + externalOf1 }
    val allCombinationsOf2 = matrixShiftTo2.allCombinations().map { it + externalOf2 }
    val allCombinationsOf3 = matrixShiftTo3.allCombinations().map { it + externalOf3 }

    println(allCombinationsOf1.intersect(allCombinationsOf2).intersect(allCombinationsOf3).first().toResultString())
}

private fun Coordinate.allCombinations(): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()

    for (newY in arrayOf(y, -y, x, -x)) {
        for (newX in arrayOf(x, -x, y, -y)) {
            if (abs(newX) != abs(newY))
                result.add(Coordinate(newY, newX))
        }
    }

    return result
}

private fun Coordinate.toResultString() = "$y,$x"