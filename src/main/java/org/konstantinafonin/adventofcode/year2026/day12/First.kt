package org.konstantinafonin.adventofcode.year2026.day12

import common.CharMatrix
import common.Resources
import common.STEP_EAST
import common.STEP_WEST
import common.toDisplayString
import kotlin.collections.Map
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.forEach
import kotlin.collections.mutableMapOf
import kotlin.collections.set
import kotlin.collections.toTypedArray

fun main() {
    val rooms = readRooms("adventofcode/year2026/day12/input.txt")

    val mundaneRoomsRegister = mutableMapOf<Pair<Char, Int>, MundaneRoom>()

    rooms.forEach {
        val mundaneRoom = it.value.mundaneRoom
        mundaneRoomsRegister[mundaneRoom.name to mundaneRoom.depth] = mundaneRoom
    }

    mundaneRoomsRegister.forEach { (key, value) ->
        println("$key to $value")
    }

    for (i in 0..8) {
        rooms.forEach {
            val zoomedMundaneRoom = performRecursion(it.value, i, mundaneRoomsRegister)
            mundaneRoomsRegister[it.key to i + 1] = zoomedMundaneRoom
        }
    }

    val fullyZoomedRoom = mundaneRoomsRegister['T' to 9]!!
    
    var shortestPath = Long.MAX_VALUE
    
    fullyZoomedRoom.perforatingPaths.forEach { (entrance, pairs) -> 
        if (entrance.side == STEP_WEST) {
            pairs.filter { it.first.side == STEP_EAST }.forEach { 
                if (it.second < shortestPath) shortestPath = it.second
            }
        }
    }

    println("RESULT = ${shortestPath - 1}")
}

fun readRooms(resource: String): Map<Char, RoomInput> {
    val string = String(Resources.readBytes(resource))

    val result = mutableMapOf<Char, RoomInput>()

    string.split("\n\n\n").forEach { roomString ->

        val parts = roomString.split("\n\n")
        val roomName = parts[0].substring(6, 7)[0]
        val recursionTemplate = Resources.asCharMatrix(parts[1].split("\n").toTypedArray())
        val mundaneRoomTemplate = Resources.asCharMatrix(parts[2].split("\n").toTypedArray())

        result[roomName] = RoomInput(
            roomName,
            recursionTemplate,
            mundaneRoomTemplate,
            mundaneRoomTemplate.toZeroLevelMundaneRoom(roomName)
        )
    }
    return result
}

data class RoomInput(
    val name: Char,
    val recursionTemplate: CharMatrix,
    val mundaneRoomTemplate: CharMatrix,
    val mundaneRoom: MundaneRoom
) {
    override fun toString(): String {
        return "{\nname: $name, \nrecursion template:\n${recursionTemplate.toDisplayString()}mundane room template:\n${mundaneRoomTemplate.toDisplayString()}mundane room: $mundaneRoom\n}"
    }
}