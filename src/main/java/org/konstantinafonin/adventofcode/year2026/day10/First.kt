package org.konstantinafonin.adventofcode.year2026.day10

import common.*

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day10/input.txt")

    val matrices = lines.toCharMatrices()
    
    var result = 1L

    for (matrix in matrices) {
        val sumOfShortestPaths = matrix.shortestPaths().sum()
        result *= sumOfShortestPaths
    }

    println("result = $result")
}

const val ROBOT = '@'
const val SHELTER = 'S'
const val PATH = '.'
const val CRYSTAL = '#'

fun CharMatrix.shortestPaths(): List<Long> {
    val robotsCoordinates = this.findAll(ROBOT)

    val result = mutableListOf<Long>()

    println("robotsCoordinates = $robotsCoordinates")
    this.display()
    
    for (robotCoordinate in robotsCoordinates) {
        val shortestPath = this.shortestPathFor(robotCoordinate)
        println("shortest path for $robotCoordinate is $shortestPath")
        result.add(shortestPath)
    }
    
    return result
}

fun CharMatrix.shortestPathFor(robotCoordinate: Coordinate): Long {
    val knownDistances = mutableMapOf<Coordinate, Long>()
    var surface = mutableSetOf<Coordinate>()
    knownDistances[robotCoordinate] = 0
    surface.add(robotCoordinate)

    while (surface.isNotEmpty()) {
        val newSurface = mutableSetOf<Coordinate>()

        for (currentCoordinate in surface) {

            val currentDistance = knownDistances[currentCoordinate]!!

            for (shift in ALL_DIRECTIONS) {
                //println(knownDistances)
                val shiftedCoordinate = currentCoordinate + shift
                val charAt = this.charAt(shiftedCoordinate)
                if (charAt == PATH && !knownDistances.containsKey(shiftedCoordinate)) {
                    newSurface.add(shiftedCoordinate)
                    knownDistances[shiftedCoordinate] = currentDistance + 1
                } else if (charAt == SHELTER) {
                    return currentDistance + 1L
                }
            }
        }
        surface = newSurface
    }
    
    throw RuntimeException("Didn't find shelter")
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