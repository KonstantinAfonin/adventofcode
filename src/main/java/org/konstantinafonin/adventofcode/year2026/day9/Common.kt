package org.konstantinafonin.adventofcode.year2026.day9

import common.*
import common.xSize
import common.ySize
import kotlin.collections.Set
import kotlin.collections.filter
import kotlin.collections.filterValues
import kotlin.collections.first
import kotlin.collections.mapOf
import kotlin.collections.mutableSetOf
import kotlin.collections.plus
import kotlin.collections.setOf
import kotlin.collections.toSet

const val OBSTRUCTION = '#'
const val DESTRUCTED_TRACE = '.'

const val VERTICAL = '|'
const val VERTICAL_PRICE = 2

const val HORIZONTAL = '-'
const val HORIZONTAL_PRICE = 3

const val UP_LEFT_CORNER = 'F'
const val UP_LEFT_PRICE = 5

const val UP_RIGHT_CORNER = '7'
const val UP_RIGHT_PRICE = 7

const val BOTTOM_LEFT_CORNER = 'L'
const val BOTTOM_LEFT_PRICE = 11

const val BOTTOM_RIGHT_CORNER = 'J'
const val BOTTOM_RIGHT_PRICE = 13

val TRACES_MAP = mapOf(
    VERTICAL to Trace(VERTICAL, VERTICAL_PRICE, setOf(STEP_NORTH, STEP_SOUTH)),
    HORIZONTAL to Trace(HORIZONTAL, HORIZONTAL_PRICE, setOf(STEP_WEST, STEP_EAST)),
    UP_LEFT_CORNER to Trace(UP_LEFT_CORNER, UP_LEFT_PRICE, setOf(STEP_SOUTH, STEP_EAST)),
    UP_RIGHT_CORNER to Trace(UP_RIGHT_CORNER, UP_RIGHT_PRICE, setOf(STEP_SOUTH, STEP_WEST)),
    BOTTOM_LEFT_CORNER to Trace(BOTTOM_LEFT_CORNER, BOTTOM_LEFT_PRICE, setOf(STEP_NORTH, STEP_EAST)),
    BOTTOM_RIGHT_CORNER to Trace(BOTTOM_RIGHT_CORNER, BOTTOM_RIGHT_PRICE, setOf(STEP_NORTH, STEP_WEST))
)

data class Trace(val character: Char, val price: Int, val shifts: Set<Coordinate>)

fun CharMatrix.price(): Long {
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

fun Coordinate.price(): Long = 1L + y + x * 1000

fun CharMatrix.constructEverythingDeduceable(): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()
    
    var localResult: Set<Coordinate>
    
    do {
        localResult = this.scanAndUpdate()
        result.addAll(localResult)
    } while (localResult.isNotEmpty())
    
    return result
}

data class Potential(val deducedShifts: Set<Coordinate>, val availableShifts: Set<Coordinate>) {
    fun potentialTraces(): Set<Trace> {
        val thoseComplyDeduced = TRACES_MAP.filterValues { it.shifts.containsAll(deducedShifts) }.values

        val totalPotentialShifts = deducedShifts + availableShifts
        return thoseComplyDeduced.filter { totalPotentialShifts.containsAll(it.shifts) }.toSet()
    }
}

fun CharMatrix.potentialOf(coordinate: Coordinate): Potential {
    val deducedShifts = mutableSetOf<Coordinate>()
    val availableShifts = mutableSetOf<Coordinate>()

    if (charAt(coordinate) == DESTRUCTED_TRACE) {

        for (shift in sequenceOf(STEP_NORTH, STEP_WEST, STEP_SOUTH, STEP_EAST)) {
            val shiftedCoordinate = coordinate + shift

            if (this.hasCoordinate(shiftedCoordinate)) {
                val charAtShifted = this[shiftedCoordinate.y.toInt()][shiftedCoordinate.x.toInt()]
                if (charAtShifted == OBSTRUCTION) {
                    continue
                } else if (charAtShifted == DESTRUCTED_TRACE) {
                    availableShifts.add(shift)
                } else {
                    val traceAtShift = TRACES_MAP[charAtShifted]!!
                    if (traceAtShift.shifts.contains(shift * -1)) {
                        deducedShifts.add(shift)
                    }
                }
            }
        }
    }

    return Potential(deducedShifts, availableShifts)
}

private fun CharMatrix.scanAndUpdate(): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()

    for (y in 0..<this.ySize()) {
        for (x in 0..<this.xSize()) {
            val currentCoordinate = Coordinate(y, x)

            val potential = potentialOf(currentCoordinate)

            val potentialTraces = potential.potentialTraces()
            if (potentialTraces.size == 1) {
                this[y][x] = potentialTraces.first().character
                result.add(Coordinate(y, x))
            }
        }
    }

    return result
}