package org.konstantinafonin.adventofcode.year2026.day3

import common.CharMatrix
import common.Resources
import common.xSize
import common.ySize

fun main() {
    val charMatrix = Resources.readCharMatrix("adventofcode/year2026/day3/input.txt")
    println(charMatrix.findSquares(squaresAt = CharMatrix::anySquaresAt))
}

fun CharMatrix.anySquaresAt(northY: Int, northX: Int): Int {

    var result = 0
    for (eastY in northY..<ySize()) {
        for (eastX in northX + 1..<xSize()) {
            if (isTree(eastY, eastX)) {
                val shiftY = eastY - northY
                val shiftX = eastX - northX

                val southY = eastY + shiftX
                val southX = eastX - shiftY

                if (isTree(southY, southX)) {
                    val westY = southY - shiftY
                    val westX = southX - shiftX

                    if (isTree(westY, westX)) {
                        result++
                    }
                }
            }
        }
    }
    return result
}

fun CharMatrix.isTree(y: Int, x: Int): Boolean {
    return y >= 0 && y <= ySize() - 1 && x >= 0 && x <= xSize() - 1 && this[y][x] == TREE
}