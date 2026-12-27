package org.konstantinafonin.adventofcode.year2026.day12

import common.*
import kotlin.math.pow

fun performRecursion(roomInput: RoomInput, fromLevel: Int, mundaneRoomsRegister: MundaneRoomsRegister): MundaneRoom {
    
    val toLevel = fromLevel + 1
    
    val recursionTemplate = roomInput.recursionTemplate

    val mundaneRoomMatrix = Array(
        recursionTemplate.ySize()
    ) { y ->
        Array(
            recursionTemplate.xSize()
        ) { x ->
            val roomName = recursionTemplate[y][x]
            mundaneRoomsRegister[roomName to fromLevel]!!
        }
    }

    val perforatingPaths = mutableMapOf<Entrance, Set<Pair<Entrance, Long>>>()
    
    mundaneRoomMatrix.edgeEntrances().forEach {
        val entranceToPaths = mundaneRoomMatrix.perforatingPathsFor(it, toLevel)
        if (entranceToPaths.second.isNotEmpty()) {
            perforatingPaths[entranceToPaths.first] = entranceToPaths.second
        }
    }

    return MundaneRoom(roomInput.name, toLevel, perforatingPaths)
}

fun MundaneRoomMatrix.edgeEntrances(): Set<EntranceInMatrix> {
    val edgeEntrances = mutableSetOf<EntranceInMatrix>()

    for (y in 0..maxCoordinate()) {
        val coordinate = Coordinate(y, 0)
        this[y][0].getPerforatingEntrances(STEP_WEST).forEach {
            edgeEntrances.add(EntranceInMatrix(coordinate, it))
        }
    }

    for (y in 0..maxCoordinate()) {
        val coordinate = Coordinate(y, maxCoordinate())
        this[y][maxCoordinate()].getPerforatingEntrances(STEP_EAST).forEach {
            edgeEntrances.add(EntranceInMatrix(coordinate, it))
        }
    }

    for (x in 0..maxCoordinate()) {
        val coordinate = Coordinate(0, x)
        this[0][x].getPerforatingEntrances(STEP_NORTH).forEach {
            edgeEntrances.add(EntranceInMatrix(coordinate, it))
        }
    }

    for (x in 0..maxCoordinate()) {
        val coordinate = Coordinate(maxCoordinate(), x)
        this[maxCoordinate()][x].getPerforatingEntrances(STEP_SOUTH).forEach {
            edgeEntrances.add(EntranceInMatrix(coordinate, it))
        }
    }

    return edgeEntrances
}

typealias MundaneRoomMatrix = Array<Array<MundaneRoom>>

fun MundaneRoomMatrix.maxCoordinate() = size - 1

fun MundaneRoomMatrix.roomAt(coordinate: Coordinate): MundaneRoom = this[coordinate.y.toInt()][coordinate.x.toInt()]

fun MundaneRoomMatrix.perforatingPathsFor(
    startingEntranceInMatrix: EntranceInMatrix,
    depth: Int,
): Pair<Entrance, Set<Pair<Entrance, Long>>> {
    val trail = mutableSetOf(startingEntranceInMatrix)

    var surface = setOf(SurfaceEntry(startingEntranceInMatrix, 0))

    val result = mutableSetOf<SurfaceEntry>()

    while (surface.isNotEmpty()) {

        val newSurface = mutableSetOf<SurfaceEntry>()

        for ((entranceInMatrix, pathToSurfaceEntrance) in surface) {

            val perforatingPathsInRoom = this.getPerforatingPaths(entranceInMatrix) ?: continue

            for ((perforationExit, pathInsideRoom) in perforatingPathsInRoom) {
                
                val exitInMatrix = EntranceInMatrix(entranceInMatrix.mundaneRoomCoordinate, perforationExit)
                val pathToExit = pathToSurfaceEntrance + pathInsideRoom
                
                if (exitInMatrix.isFacingOutwards(size)) {
                    result.add(SurfaceEntry(exitInMatrix, pathToExit))
                    continue
                }
                
                val exitSide = perforationExit.side
                val adjacentMundaneRoomCoordinate = entranceInMatrix.mundaneRoomCoordinate + exitSide

                val adjacentMundaneRoom = this.roomAt(adjacentMundaneRoomCoordinate)
                val adjacentPerforatingEntrances = adjacentMundaneRoom.getPerforatingEntrances(exitSide * -1)

                val adjacentPerforatingEntrance = adjacentPerforatingEntrances.firstOrNull { it.number == perforationExit.number }

                if (adjacentPerforatingEntrance != null) {

                    val adjacentPerforatingEntranceInMatrix = EntranceInMatrix(adjacentMundaneRoomCoordinate, adjacentPerforatingEntrance)
                    
                    if (trail.contains(adjacentPerforatingEntranceInMatrix)) continue
                    
                    newSurface.add(SurfaceEntry(adjacentPerforatingEntranceInMatrix, pathToExit))
                    trail.add(adjacentPerforatingEntranceInMatrix)
                }
            }
        }

        surface = newSurface
    }

    val startingEntrance = startingEntranceInMatrix.toEntrance(size, depth)

    val perforatingPaths = mutableSetOf<Pair<Entrance, Long>>()

    for ((entranceInMatrix, pathToIt) in result) {
        perforatingPaths.add(entranceInMatrix.toEntrance(size, depth) to pathToIt)
    }

    return startingEntrance to perforatingPaths
}

fun MundaneRoomMatrix.getPerforatingPaths(entranceInMatrix: EntranceInMatrix): Set<Pair<Entrance, Long>>? {
    val mundaneRoom = this.roomAt(entranceInMatrix.mundaneRoomCoordinate)

    return mundaneRoom.perforatingPaths[entranceInMatrix.entranceInRoom]
}

data class EntranceInMatrix(val mundaneRoomCoordinate: Coordinate, val entranceInRoom: Entrance) {
    fun isFacingOutwards(matrixSideLength: Int): Boolean =
        isOnWestBorder() && entranceInRoom.side == STEP_WEST ||
                isOnNorthBorder() && entranceInRoom.side == STEP_NORTH ||
                isOnEastBorder(matrixSideLength) && entranceInRoom.side == STEP_EAST ||
                isOnSouthBorder(matrixSideLength) && entranceInRoom.side == STEP_SOUTH

    private fun isOnSouthBorder(matrixSideLength: Int): Boolean = mundaneRoomCoordinate.y == matrixSideLength - 1L
    private fun isOnEastBorder(matrixSideLength: Int): Boolean = mundaneRoomCoordinate.x == matrixSideLength - 1L
    private fun isOnNorthBorder(): Boolean = mundaneRoomCoordinate.y == 0L
    private fun isOnWestBorder(): Boolean = mundaneRoomCoordinate.x == 0L

    fun toEntrance(templateSize: Int, depth: Int): Entrance {
        val entrancesInRoomSide = templateSize.toDouble().pow(depth - 1).toLong()
        if (!this.isFacingOutwards(templateSize)) {
            throw RuntimeException("$this is not facing outwards")
        } else {
            when {
                isOnWestBorder() -> {
                    val number = mundaneRoomCoordinate.y * entrancesInRoomSide + entranceInRoom.number
                    return Entrance(STEP_WEST, number)
                }

                isOnNorthBorder() -> {
                    val number = mundaneRoomCoordinate.x * entrancesInRoomSide + entranceInRoom.number
                    return Entrance(STEP_NORTH, number)
                }

                isOnEastBorder(templateSize) -> {
                    val number = mundaneRoomCoordinate.y * entrancesInRoomSide + entranceInRoom.number
                    return Entrance(STEP_EAST, number)
                }

                isOnSouthBorder(templateSize) -> {
                    val number = mundaneRoomCoordinate.x * entrancesInRoomSide + entranceInRoom.number
                    return Entrance(STEP_SOUTH, number)
                }

                else -> throw RuntimeException("can't transform $this to entrance")
            }
        }
    }
}

data class SurfaceEntry(val entranceInMatrix: EntranceInMatrix, val pathToIt: Long)