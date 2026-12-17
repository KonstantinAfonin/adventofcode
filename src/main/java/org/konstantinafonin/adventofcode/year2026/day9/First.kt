package org.konstantinafonin.adventofcode.year2026.day9

import common.*

private const val OBSTRUCTION = '#'
private const val DESTRUCTED_TRACE = '.'

private const val VERTICAL = '|'
private const val VERTICAL_PRICE = 2

private const val HORIZONTAL = '-'
private const val HORIZONTAL_PRICE = 3

private const val UP_LEFT_CORNER = 'F'
private const val UP_LEFT_PRICE = 5

private const val UP_RIGHT_CORNER = '7'
private const val UP_RIGHT_PRICE = 7

private const val BOTTOM_LEFT_CORNER = 'L'
private const val BOTTOM_LEFT_PRICE = 11

private const val BOTTOM_RIGHT_CORNER = 'J'
private const val BOTTOM_RIGHT_PRICE = 13

val TRACES_MAP = mapOf(
    VERTICAL to Trace(VERTICAL_PRICE, setOf(STEP_NORTH, STEP_SOUTH)),
    HORIZONTAL to Trace(HORIZONTAL_PRICE, setOf(STEP_WEST, STEP_EAST)),
    UP_LEFT_CORNER to Trace(UP_LEFT_PRICE, setOf(STEP_SOUTH, STEP_EAST)),
    UP_RIGHT_CORNER to Trace(UP_RIGHT_PRICE, setOf(STEP_SOUTH, STEP_WEST)),
    BOTTOM_LEFT_CORNER to Trace(BOTTOM_LEFT_PRICE, setOf(STEP_NORTH, STEP_EAST)),
    BOTTOM_RIGHT_CORNER to Trace(BOTTOM_RIGHT_PRICE, setOf(STEP_NORTH, STEP_WEST))
)

fun main() {
    val matrix: CharMatrix = Resources.readCharMatrix("adventofcode/year2026/day9/test_input.txt")

    var updated = true
    while (updated) {
        updated = matrix.scanAndUpdate()
    }

    Output.write(matrix, System.out)

    println(matrix.price())
}

private fun CharMatrix.scanAndUpdate(): Boolean {
    var result = false

    for (y in 0..<this.ySize()) {
        for (x in 0..<this.xSize()) {
            val currentCoordinate = Coordinate(y, x)

            val charAt = this[currentCoordinate.y.toInt()][currentCoordinate.x.toInt()]
            if (charAt == DESTRUCTED_TRACE) {
                val deducedShifts = mutableSetOf<Coordinate>()
                val availableShifts = mutableSetOf<Coordinate>()

                for (shift in sequenceOf(STEP_NORTH, STEP_WEST, STEP_SOUTH, STEP_EAST)) {
                    val shiftedCoordinate = currentCoordinate + shift

                    if (this.hasCoordinate(shiftedCoordinate)) {
                        val charAtShifted = this[shiftedCoordinate.y.toInt()][shiftedCoordinate.x.toInt()]
                        if (charAtShifted == OBSTRUCTION) {
                            continue
                        } else if (charAtShifted == DESTRUCTED_TRACE) {
                            availableShifts.add(shift)
                        } else {
                            val traceAtShift = TRACES_MAP[charAtShifted]!!
                            if (traceAtShift.availableShifts.contains(shift * -1)) {
                                deducedShifts.add(shift)
                            }
                        }
                    }
                }
                
                val finalShifts = mutableSetOf<Coordinate>()
                finalShifts.addAll(deducedShifts)
                
                if (finalShifts.size < 2) {
                    if (finalShifts.size + availableShifts.size == 2) {
                        finalShifts.addAll(availableShifts)
                    }
                }

                if (finalShifts.size > 2) {
                    throw RuntimeException("INVALID STATE at $currentCoordinate")
                }

                for ((traceCharacter, trace) in TRACES_MAP) {
                    if (trace.availableShifts == finalShifts) {
                        this[y][x] = traceCharacter
                        result = true
                        break
                    }
                }
            }
        }
    }

    return result
}

data class Trace(val price: Int, val availableShifts: Set<Coordinate>)

private fun CharMatrix.price(): Long {
    var result = 0L

    for (y in 0..<this.ySize()) {
        for (x in 0..<this.xSize()) {
            val trace = TRACES_MAP[this[y][x]]
            if (trace != null) {
                result += Coordinate(y, x).price() * trace.price
            }
        }
    }

    return result
}

private fun Coordinate.price(): Long = 1L + y + x * 1000