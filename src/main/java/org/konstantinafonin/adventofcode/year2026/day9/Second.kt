package org.konstantinafonin.adventofcode.year2026.day9

import common.*
import common.times
import common.xSize
import common.ySize
import kotlin.collections.Set
import kotlin.collections.first
import kotlin.collections.forEach
import kotlin.collections.isNotEmpty
import kotlin.collections.minus
import kotlin.collections.mutableSetOf
import kotlin.collections.setOf

fun main() {
    val startTime = System.currentTimeMillis()
    val matrix: CharMatrix = Resources.readCharMatrix("adventofcode/year2026/day9/input.txt")
    matrix.constructEverythingDeduceable()
    println("matrix.numberOfDestructedTraces() = ${matrix.numberOfDestructedTraces()}")

    matrix.findSingleConnectedCircuit()
    val endTime = System.currentTimeMillis()
    println("matrix.price() = ${matrix.price()}, time taken = ${(endTime - startTime) / 1000}")
}

fun CharMatrix.findSingleConnectedCircuit() {
    val allDestructuredTraces = this.findAll(DESTRUCTED_TRACE)
    val firstNonObstruction = this.firstNonObstruction()
    val maxNumberOfTraces = this.maxNumberOfTraces()
    this.proceedWith(allDestructuredTraces, firstNonObstruction, maxNumberOfTraces)
}

fun CharMatrix.proceedWith(
    destructedTracesLeft: Set<Coordinate>,
    firstNonObstruction: Coordinate,
    maxNumberOfTraces: Int
): Boolean {
    val currentCoordinate = destructedTracesLeft.first()
    val potentialTraces = this.potentialOf(currentCoordinate).potentialTraces()
    if (potentialTraces.isNotEmpty()) {
        for ((character) in potentialTraces) {
            this.setAt(currentCoordinate, character)
            if (this.reachableFrom(firstNonObstruction).size == maxNumberOfTraces()) {
                val newDestructedTracesLeft = destructedTracesLeft - currentCoordinate
                if (newDestructedTracesLeft.isEmpty()) {
                    if (this.hasSingleConnectedCircuit(firstNonObstruction, maxNumberOfTraces)) {
                        return true
                    }
                } else {
                    val result = proceedWith(newDestructedTracesLeft, firstNonObstruction, maxNumberOfTraces)
                    if (result) {
                        return true
                    }
                }
            }
            this.setAt(currentCoordinate, DESTRUCTED_TRACE)
        }
    }
    return false
}

val allShifts = setOf(STEP_NORTH, STEP_WEST, STEP_SOUTH, STEP_EAST)

fun CharMatrix.reachableFrom(coordinate: Coordinate): Set<Coordinate> {
    if (!hasCoordinate(coordinate) || charAt(coordinate) == OBSTRUCTION) {
        throw RuntimeException("can't calculate reachability from ${charAt(coordinate)} at $coordinate")
    }

    val result = mutableSetOf(coordinate)
    var surface = mutableSetOf(coordinate)

    while (surface.isNotEmpty()) {
        val newSurface = mutableSetOf<Coordinate>()
        //println("surface = $surface")

        for (surfaceCoordinate in surface) {

            val charAt = charAt(surfaceCoordinate)

            val shiftsFrom = if (charAt == DESTRUCTED_TRACE) allShifts else TRACES_MAP[charAt]!!.shifts

            for (shiftFrom in shiftsFrom) {
                val shiftedCoordinate = surfaceCoordinate + shiftFrom

                if (hasCoordinate(shiftedCoordinate) && !result.contains(shiftedCoordinate)) {
                    val charAtShifted = charAt(shiftedCoordinate)
                    if (charAtShifted != OBSTRUCTION) {
                        val reachableAtShifted =
                            charAtShifted == DESTRUCTED_TRACE || TRACES_MAP[charAtShifted]!!.shifts.contains(shiftFrom * -1)

                        if (reachableAtShifted) {
                            result.add(shiftedCoordinate)
                            newSurface.add(shiftedCoordinate)
                        }
                    }
                }
            }
        }
        surface = newSurface
    }

    return result
}

fun CharMatrix.firstNonObstruction(): Coordinate {
    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            if (this[y][x] != OBSTRUCTION) {
                return Coordinate(y, x)
            }
        }
    }
    throw RuntimeException("All is obstructed")
}

fun CharMatrix.numberOfDestructedTraces() = numberOf(DESTRUCTED_TRACE)

fun CharMatrix.numberOf(char: Char): Int {
    var result = 0
    forEach { it -> it.forEach { if (it == char) result++ } }
    return result
}

fun CharMatrix.findAll(char: Char): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()

    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            if (this[y][x] == char) {
                result.add(Coordinate(y, x))
            }
        }
    }

    return result
}

fun CharMatrix.numberOfObstructions(): Int = numberOf(OBSTRUCTION)

fun CharMatrix.maxNumberOfTraces(): Int = this.xSize() * this.ySize() - this.numberOfObstructions()

fun CharMatrix.hasSingleConnectedCircuit(startAt: Coordinate, maxNumberOfTraces: Int): Boolean {
    var currentCoordinate: Coordinate? = startAt
    val touchedCoordinates = mutableSetOf(startAt)

    var nextCoordinate: Coordinate?
    do {
        nextCoordinate = this.newCoordinateToStepTo(currentCoordinate!!, touchedCoordinates)

        if (nextCoordinate == null) {
            return touchedCoordinates.size == maxNumberOfTraces && this.areConnected(currentCoordinate, startAt)
        } else {
            touchedCoordinates.add(nextCoordinate)
            currentCoordinate = nextCoordinate
        }
    } while (true)
}

fun CharMatrix.newCoordinateToStepTo(currentlyAt: Coordinate, touchedCoordinates: Set<Coordinate>): Coordinate? {
    val currentTrace = TRACES_MAP[this.charAt(currentlyAt)] ?: return null

    for (shift in currentTrace.shifts) {
        val newCoordinate = currentlyAt + shift
        if (touchedCoordinates.contains(newCoordinate)) {
            continue
        }
        val charAtNewCoordinate = this.charAt(newCoordinate)
        if (charAtNewCoordinate == OBSTRUCTION || charAtNewCoordinate == DESTRUCTED_TRACE) {
            continue
        } else {
            val traceAtNewCoordinate = TRACES_MAP[charAtNewCoordinate]!!
            if (traceAtNewCoordinate.shifts.contains(shift * -1)) {
                return newCoordinate
            }
        }
    }
    return null
}

fun CharMatrix.areConnected(from: Coordinate, to: Coordinate): Boolean {
    val traceFrom = TRACES_MAP[this.charAt(from)]
    val traceTo = TRACES_MAP[this.charAt(to)]
    if (traceFrom != null && traceTo != null) {
        val linkedFromFrom = this.getCoordinatesLinkedFrom(from)
        val linkedFromTo = this.getCoordinatesLinkedFrom(to)

        return linkedFromFrom.contains(to) && linkedFromTo.contains(from)
    }

    return false
}

fun CharMatrix.getCoordinatesLinkedFrom(coordinate: Coordinate): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()

    if (coordinate.isWithinMatix(this)) {
        val traceAtCoordinate = TRACES_MAP[this.charAt(coordinate)]
        if (traceAtCoordinate != null) {
            for (shift in traceAtCoordinate.shifts) {
                val shiftedCoordinate = coordinate + shift
                if (shiftedCoordinate.isWithinMatix(this)) {
                    result.add(shiftedCoordinate)
                }
            }
        }
    }
    return result
}