package org.konstantinafonin.adventofcode.year2026.day3

import common.CharMatrix
import common.Resources
import common.xSize
import common.ySize
import kotlin.math.min

fun main() {
    val charMatrix = Resources.readCharMatrix("adventofcode/year2026/day3/input.txt")
    println(charMatrix.findSquares(squaresAt = CharMatrix::straightSquaresAt))
}

fun CharMatrix.straightSquaresAt(y: Int, x: Int): Int {
    var result = 0
    for (squareSize in 1..min(ySize() - y - 1, xSize() - x - 1)) {
        if (this[y][x] == TREE && this[y + squareSize][x] == TREE && this[y][x + squareSize] == TREE && this[y + squareSize][x + squareSize] == TREE) {
            result++
        }
    }
    return result
}
    
    
