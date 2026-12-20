package org.konstantinafonin.adventofcode.year2026.day10

import common.CharMatrix
import common.Coordinate
import common.STEP_EAST
import common.STEP_NORTH
import common.STEP_SOUTH
import common.STEP_WEST
import common.toCharMatrix

const val ROBOT = '@'
const val SHELTER = 'S'
const val PATH = '.'
const val CRYSTAL = '#'

fun List<Coordinate>.asInstructionsString(): String {
    val result: StringBuilder = StringBuilder()
    for (coordinate in this) {
        result.append(
            when (coordinate) {
                STEP_SOUTH -> 'D'
                STEP_NORTH -> 'U'
                STEP_WEST -> 'R'
                STEP_EAST -> 'L'
                else -> throw RuntimeException("invalid instruction $coordinate")
            }
        )
    }
    return result.toString()
}

fun Array<String>.toCharMatrices(): List<CharMatrix> {
    val result = mutableListOf<CharMatrix>()
    val currentMatrix = mutableListOf<String>()

    for ((index, line) in this.withIndex()) {
        if (line.isEmpty()) {
            result.add(currentMatrix.toCharMatrix())
            currentMatrix.clear()
        } else {
            currentMatrix.add(line)
            if (index == this.lastIndex) {
                result.add(currentMatrix.toCharMatrix())
            }
        }
    }
    return result
}