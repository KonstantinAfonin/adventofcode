package org.konstantinafonin.adventofcode.year2026.day10

import common.*

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day10/input.txt")
    val charMatrices = lines.toCharMatrices()

    var result = 1L

    val beforeTimestamp = System.currentTimeMillis()

    for ((index, charMatrix) in charMatrices.withIndex()) {

        val sheltersMap = charMatrix.buildSheltersMap()

        var singleShortestPathForAll: Long? = null

        var initialMaxStepsCap = minEvaluatedStepsToShelter(charMatrix.findAll(ROBOT), sheltersMap)

        while (singleShortestPathForAll == null) {
            singleShortestPathForAll = charMatrix.singleShortestPathForAll(sheltersMap, initialMaxStepsCap++)
            println("singleShortestPathForAll = $singleShortestPathForAll for matrix #${index} with $initialMaxStepsCap cap")
        }

        result *= singleShortestPathForAll
    }

    val afterTimestamp = System.currentTimeMillis()

    // result = 949939200, time = 264
    println("result = $result, time = ${(afterTimestamp - beforeTimestamp) / 1000}")
}

private fun CharMatrix.singleShortestPathForAll(
    sheltersMap: Map<Coordinate, List<Coordinate>>,
    capOnMaxSteps: Int
): Long? {
    val robotsCoordinates = this.findAll(ROBOT)
    val allInSheltersCoordinates = this.findAll(SHELTER)

    var previousSurface: Set<Set<Coordinate>>?
    var surface = mutableSetOf(robotsCoordinates)

    var currentDistance = 0L
    var generationNumber = 0

    while (surface.isNotEmpty()) {
        generationNumber++
        val newSurface = mutableSetOf<Set<Coordinate>>()

        var maxStepsToShelterInGeneration = minEvaluatedStepsToShelter(robotsCoordinates, sheltersMap)

        for (currentCoordinates in surface) {
            for (shift in ALL_DIRECTIONS) {
                val shiftedCoordinates = this.sendInstruction(currentCoordinates, shift)

                val evaluatedStepsToShelter = minEvaluatedStepsToShelter(shiftedCoordinates, sheltersMap)
                if (evaluatedStepsToShelter + generationNumber > capOnMaxSteps) {
                    continue
                }

                if (evaluatedStepsToShelter > maxStepsToShelterInGeneration) {
                    maxStepsToShelterInGeneration = evaluatedStepsToShelter
                }

                if (shiftedCoordinates == allInSheltersCoordinates) {
                    return currentDistance + 1
                } else {
                    newSurface.add(shiftedCoordinates)
                }
            }
        }

        currentDistance++

        previousSurface = surface
        surface = (newSurface - previousSurface).toMutableSet()
    }
    return null
}

fun CharMatrix.sendInstruction(robotsCoordinates: Set<Coordinate>, instruction: Coordinate): Set<Coordinate> {
    return robotsCoordinates.map {
        val shiftedCoordinate = it + instruction
        if (this.charAt(shiftedCoordinate) != CRYSTAL) {
            shiftedCoordinate
        } else {
            it
        }
    }.toSet()
}

fun minEvaluatedStepsToShelter(coordinates: Set<Coordinate>, sheltersMap: Map<Coordinate, List<Coordinate>>): Int {
    var maxStepsToShelter = 0

    for (coordinate in coordinates) {
        val stepsToShelter = sheltersMap[coordinate]!!.size

        if (maxStepsToShelter < stepsToShelter) {
            maxStepsToShelter = stepsToShelter
        }
    }

    return maxStepsToShelter
}

fun CharMatrix.buildSheltersMap(): Map<Coordinate, List<Coordinate>> {

    val result = mutableMapOf<Coordinate, List<Coordinate>>()

    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            val currentCoordinate = Coordinate(y, x)
            if (charAt(currentCoordinate) != CRYSTAL) {
                val pathFrom = pathToShelterFrom(currentCoordinate)
                result[currentCoordinate] = pathFrom
            }
        }
    }

    return result
}

fun CharMatrix.pathToShelterFrom(
    initialCoordinate: Coordinate,
): List<Coordinate> {
    if (charAt(initialCoordinate) == SHELTER) return listOf()

    val result = mutableListOf<List<Coordinate>>()

    findAllPathsFrom(initialCoordinate, setOf(initialCoordinate), listOf(), result)
    if (result.size != 1) throw RuntimeException("number of paths is ${result.size}, not prepared for this")
    return result.first()
}

fun CharMatrix.findAllPathsFrom(
    currentCoordinate: Coordinate,
    trail: Set<Coordinate>,
    instructionsSoFar: List<Coordinate>,
    collector: MutableList<List<Coordinate>>,
) {
    for (instruction in ALL_DIRECTIONS) {
        val shiftedCoordinate = currentCoordinate + instruction
        if (!hasCoordinate(shiftedCoordinate) || trail.contains(shiftedCoordinate)) {
            continue
        }
        val charAt = charAt(shiftedCoordinate)
        if (charAt == CRYSTAL) {
            continue
        }

        val newInstructions = instructionsSoFar + instruction
        val newTrail = trail + shiftedCoordinate

        if (charAt == SHELTER) {
            collector.add(newInstructions)
            return
        }

        findAllPathsFrom(shiftedCoordinate, newTrail, newInstructions, collector)
    }
}
