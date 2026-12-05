package org.konstantinafonin.adventofcode.year2026.day2

import common.Resources

const val WAYPOINTS_ORDER = "roygbv"

fun main() {

    val inputLine = Resources.readLines("adventofcode/year2026/day2/input.txt")[0]

    var totalDistance: Long = 0

    println(inputLine)

    var currentWaypoint = 'r'

    for ((index, nextWaypoint) in inputLine.withIndex()) {
        val distanceTo = currentWaypoint.distanceToWaypoint(nextWaypoint)
        totalDistance += distanceTo
        println("current char $currentWaypoint, next char $nextWaypoint, distanceTo $distanceTo, total distance $totalDistance")
        currentWaypoint = nextWaypoint
    }

    println(totalDistance)
}

fun Char.distanceToWaypoint(another: Char): Int {
    val thisIndex = WAYPOINTS_ORDER.indexOf(this)
    val anotherIndex = WAYPOINTS_ORDER.indexOf(another)
    val distance = anotherIndex - thisIndex
    return if (distance > 0) distance else distance + WAYPOINTS_ORDER.length
}