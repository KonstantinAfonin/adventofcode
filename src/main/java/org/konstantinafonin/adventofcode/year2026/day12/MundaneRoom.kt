package org.konstantinafonin.adventofcode.year2026.day12

import common.ALL_DIRECTIONS
import common.CharMatrix
import common.Coordinate
import common.STEP_EAST
import common.STEP_NORTH
import common.STEP_SOUTH
import common.STEP_WEST
import common.charAt
import common.hasCoordinate
import common.plus
import common.ySize

typealias MundaneRoomsRegister = Map<Pair<Char, Int>, MundaneRoom>

data class MundaneRoom(val name: Char, val depth: Int, val perforatingPaths: Map<Entrance, Set<Pair<Entrance, Long>>>) {
    
    fun getPerforatingEntrances(side: Coordinate): Set<Entrance> {
        return perforatingPaths.keys.filter { it.side == side }.toSet()
    }
    
    override fun toString(): String {
        return "[$name depth $depth, reachability: $perforatingPaths]"
    }
}

data class Entrance(val side: Coordinate, val number: Long) {

    override fun toString(): String {
        val sideString = when (side) {
            STEP_WEST -> "W"
            STEP_NORTH -> "N"
            STEP_EAST -> "E"
            STEP_SOUTH -> "S"
            else -> throw RuntimeException("invalid side in Entrance: $side")
        }

        return "$sideString$number"
    }
}

const val WALL = '#'

private val ZERO_LEVEL_WEST_ENTRANCE = Entrance(STEP_WEST, 0)
private val ZERO_LEVEL_NORTH_ENTRANCE = Entrance(STEP_NORTH, 0)
private val ZERO_LEVEL_EAST_ENTRANCE = Entrance(STEP_EAST, 0)
private val ZERO_LEVEL_SOUTH_ENTRANCE = Entrance(STEP_SOUTH, 0)

fun CharMatrix.toZeroLevelMundaneRoom(name: Char): MundaneRoom {
    val middleCoordinate = ySize() / 2
    val perforatingPaths = mutableMapOf<Entrance, MutableSet<Pair<Entrance, Long>>>()

    val westEntranceCoordinate = Coordinate(middleCoordinate, 0)
    val northEntranceCoordinate = Coordinate(0, middleCoordinate)
    val eastEntranceCoordinate = Coordinate(middleCoordinate, ySize() - 1)
    val southEntranceCoordinate = Coordinate(ySize() - 1, middleCoordinate)
    
    val coordinateToEntrance = mapOf(
        westEntranceCoordinate to ZERO_LEVEL_WEST_ENTRANCE,
        northEntranceCoordinate to ZERO_LEVEL_NORTH_ENTRANCE,
        eastEntranceCoordinate to ZERO_LEVEL_EAST_ENTRANCE,
        southEntranceCoordinate to ZERO_LEVEL_SOUTH_ENTRANCE,
    )
    
    addPerforatingPaths(westEntranceCoordinate, coordinateToEntrance, perforatingPaths)
    addPerforatingPaths(northEntranceCoordinate, coordinateToEntrance, perforatingPaths)
    addPerforatingPaths(eastEntranceCoordinate, coordinateToEntrance, perforatingPaths)
    addPerforatingPaths(southEntranceCoordinate, coordinateToEntrance, perforatingPaths)
    
    return MundaneRoom(name, 0, perforatingPaths)
}

private fun CharMatrix.addPerforatingPaths(
    fromCoordinate: Coordinate,
    coordinateToEntrance: Map<Coordinate, Entrance>,
    perforatingPaths: MutableMap<Entrance, MutableSet<Pair<Entrance, Long>>>,
) {
    val fromEntrance = coordinateToEntrance[fromCoordinate]!!
    val perforatingPathsSet = perforatingPaths.getOrDefault(fromEntrance, mutableSetOf())
    
    for ((toCoordinate, _) in coordinateToEntrance) {
        if (toCoordinate == fromCoordinate) continue
        
        val toEntrance = coordinateToEntrance[toCoordinate]!!
        
        shortestPathBetween(fromCoordinate, toCoordinate)?.also {
            perforatingPathsSet.add(toEntrance to it)
            perforatingPaths[fromEntrance] = perforatingPathsSet
        }
    }
}


fun CharMatrix.shortestPathBetween(first: Coordinate, second: Coordinate): Long? {
    val knownDistances = mutableMapOf<Coordinate, Long>()
    var surface = mutableSetOf<Coordinate>()
    knownDistances[first] = 1
    surface.add(first)

    while (surface.isNotEmpty()) {
        val newSurface = mutableSetOf<Coordinate>()

        for (currentCoordinate in surface) {

            val currentDistance = knownDistances[currentCoordinate]!!

            for (shift in ALL_DIRECTIONS) {
                val shiftedCoordinate = currentCoordinate + shift

                if (!this.hasCoordinate(shiftedCoordinate)) {
                    continue
                }

                val charAt = this.charAt(shiftedCoordinate)

                if (shiftedCoordinate == second) {
                    return currentDistance + 1L
                } else if (charAt != WALL && !knownDistances.containsKey(shiftedCoordinate)) {
                    newSurface.add(shiftedCoordinate)
                    knownDistances[shiftedCoordinate] = currentDistance + 1
                }
            }
        }
        surface = newSurface
    }
    return null
}
