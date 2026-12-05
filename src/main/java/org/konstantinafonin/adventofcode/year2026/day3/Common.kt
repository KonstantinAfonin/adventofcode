package org.konstantinafonin.adventofcode.year2026.day3

import common.CharMatrix
import common.xSize
import common.ySize
import kotlin.math.min

const val TREE = '#'

fun CharMatrix.findSquares(squaresAt: CharMatrix.(Int, Int) -> Int): Int {
    var result = 0

    val ySize = ySize()
    val xSize = xSize()
    for (y in 0..<ySize) {
        for (x in 0..<xSize) {
            if (this[y][x] == TREE) {
                val squaresAt = squaresAt(y, x)
                result += squaresAt
            }
        }
    }
    
    return result
}