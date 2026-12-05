package org.konstantinafonin.adventofcode.year2026.day2

import common.Resources

fun main() {
    val inputLine = Resources.readLines("adventofcode/year2026/day2/input.txt")[0]

    val inputMap = inputLine.toInputMap()

    println(inputMap)
    println(inputMap.remainingWaypointsCount())

    var currentWaypoint = 'r'
    var currentDistance = 0

    while (inputMap.remainingWaypointsCount() > 0) {
        for (distance in 6 downTo 1) {
            val waypointAtDistance = waypointAtDistance(currentWaypoint, distance)
            val waypointsLeft = inputMap[waypointAtDistance]
            if (waypointsLeft != null && waypointsLeft > 0) {
                currentDistance += distance
                currentWaypoint = waypointAtDistance
                inputMap[waypointAtDistance] = waypointsLeft - 1
                println("picked waypoint $waypointAtDistance at distance $distance, current distance $currentDistance, current map $inputMap, current remaining waypoints count ${inputMap.remainingWaypointsCount()}")
                break
            }
        }
    }

    println(currentDistance)
}

fun Map<Char, Int>.remainingWaypointsCount(): Int = this.values.sum()

fun waypointAtDistance(currentWaypoint: Char, targetDistance: Int): Char {
    val currentIndex = WAYPOINTS_ORDER.indexOf(currentWaypoint)
    val normalizedDistance: Int = (currentIndex + targetDistance) % WAYPOINTS_ORDER.length
    return WAYPOINTS_ORDER[normalizedDistance]
}

fun String.toInputMap(): MutableMap<Char, Int> {

    val result = mutableMapOf<Char, Int>()

    this.forEach { char ->
        result[char] = result.getOrDefault(char, 0) + 1
    }

    return result
}