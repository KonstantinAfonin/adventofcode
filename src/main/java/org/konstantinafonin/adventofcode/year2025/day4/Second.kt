package org.konstantinafonin.adventofcode.year2025.day4

import common.Coordinate
import common.Resources

private const val ROLL = '@'
private const val EMPTY = '.'

fun main() {
    val matrix = Resources.readCharMatrix("adventofcode/year2025/day4/input.txt")

    var result = 0

    var collectableRolls: List<Coordinate>

    do {
        collectableRolls = getCollectableRolls(matrix)
        result += collectableRolls.count()

        for (roll in collectableRolls) {
            matrix[roll.yInt][roll.xInt] = EMPTY
        }

    } while (collectableRolls.isNotEmpty())

    println(result)
}

private fun Char.isRoll(): Boolean {
    return this == ROLL
}

private fun getCollectableRolls(matrix: Array<CharArray>): List<Coordinate> {
    val result = mutableListOf<Coordinate>()

    for (y in matrix.indices) {
        for (x in matrix[y].indices) {
            if (matrix[y][x].isRoll() && canAccess(y, x, matrix)) {
                result.add(Coordinate(y, x))
            }
        }
    }

    return result
}

private fun canAccess(y: Int, x: Int, matrix: Array<CharArray>): Boolean {
    var numberOfRollsAround = 0

    for (yLocal in y - 1..y + 1) {

        if (yLocal >= matrix.size || yLocal < 0) continue

        for (xLocal in x - 1..x + 1) {
            if (xLocal >= matrix[yLocal].size || xLocal < 0) continue
            if (matrix[yLocal][xLocal].isRoll()) {
                numberOfRollsAround++
            }
        }
    }

    numberOfRollsAround--
    return numberOfRollsAround < 4
}