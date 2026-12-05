package org.konstantinafonin.adventofcode.year2025.day9.second

import common.Coordinate
import common.Resources
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

fun main() {

    val inputLines = Resources.readLines("adventofcode/year2025/day9/input.txt").toMutableList()

    val floor = mutableMapOf<Long, Line>()

    var previousCoordinate: Coordinate? = null

    inputLines.add(inputLines[0])

    val coordinates = mutableSetOf<Coordinate>()

    var previousEdgeIsHorizontal: Boolean? = null
    var previousEdgeIsVertical: Boolean? = null

    println(inputLines)

    for (inputLine in inputLines) {
        val coordinate = inputLine.split(",").let { Coordinate(it[1].toInt(), it[0].toInt()) }

        coordinates.add(coordinate)

        //println("appending coordinate $coordinate")

        if (previousCoordinate != null) {
            // horizontal edge
            if (previousCoordinate.x == coordinate.x) {

                if ((previousEdgeIsHorizontal == null) || previousEdgeIsVertical!!) {
                    previousEdgeIsHorizontal = true
                    previousEdgeIsVertical = false
                } else if (previousEdgeIsHorizontal) {
                    println("ALARM!!! horizontal twice")
                }

                //println("same x $previousCoordinate $coordinate")
                val minY = min(previousCoordinate.y, coordinate.y)
                val maxY = max(previousCoordinate.y, coordinate.y)
                for (y in minY..maxY) {
                    if (y != previousCoordinate.y) {
                        val line = floor.getOrDefault(y, Line())
                        line.appendIntersection(coordinate.x)
                        floor[y] = line
                    }
                }
            } else if (previousCoordinate.y == coordinate.y) {
                
                //println("same y $previousCoordinate $coordinate")
                val line = floor.getOrDefault(coordinate.y, Line())
                line.appendIntersection(previousCoordinate.x)
                line.appendIntersection(coordinate.x)
                floor[coordinate.y] = line
            } else {
                throw RuntimeException("non-vertical line detected: $previousCoordinate, $coordinate")
            }
        }

        previousCoordinate = coordinate
    }

    //println(floor.toSortedMap())

    for (line in floor.values) {
        line.normalize()
    }

    //println(floor.toSortedMap())

    val coordinatesList = coordinates.toList()

    println("coordinatesList.size = ${coordinatesList.size}")
    println("number of lines: ${floor.keys.size}")

    var maxArea = 0L

    for (i in 0 until coordinatesList.size - 1) {
        for (j in i + 1 until coordinatesList.size) {
            val coordinateI = coordinatesList[i]
            val coordinateJ = coordinatesList[j]
            val currentArea = (abs(coordinateI.x - coordinateJ.x) + 1) * (abs(coordinateI.y - coordinateJ.y) + 1)
            if (currentArea > maxArea) {
                if (isValidRectangle(coordinateI, coordinateJ, floor)) {
                    maxArea = currentArea
                    println(coordinateJ)
                    println(coordinateI)
                    println(currentArea)
                }
            }
        }
    }

    println(maxArea)

}

fun isValidRectangle(coordinateI: Coordinate, coordinateJ: Coordinate, floor: Map<Long, Line>): Boolean {
    val minX = min(coordinateI.x, coordinateJ.x)
    val maxX = max(coordinateI.x, coordinateJ.x)
    val minY = min(coordinateI.y, coordinateJ.y)
    val maxY = max(coordinateI.y, coordinateJ.y)

    for (y in minY..maxY) {
        val line = floor[y]!!
        if (!line.withinIntervals(minX, maxX)) {
            return false
        }
    }

    return true
}

class Line() {

    val intervals = mutableListOf<Pair<Long, Long>>()
    var unfinishedIntervalAt: Long? = null

    fun appendIntersection(at: Long) {
        if (unfinishedIntervalAt == null) {
//            var needToAddIntersection = true
//            for (interval in intervals) {
//                if (interval.first == at || interval.second == at) {
//                    needToAddIntersection = false
//                }
//            }
//
//            if (needToAddIntersection) {
            unfinishedIntervalAt = at
//            }
        } else {
            appendInterval(unfinishedIntervalAt!!, at)
            unfinishedIntervalAt = null
        }
    }

    private fun appendInterval(fromY: Long, toY: Long) {
        val max = max(fromY, toY)
        val min = min(fromY, toY)

        intervals.add(Pair(min, max))

        unfinishedIntervalAt = null
    }

    fun normalize() {

        if (unfinishedIntervalAt != null) {
            println("unfinished interval: $this")
        }

        intervals.sortWith { a, b -> a.first.compareTo(b.first) }

        var normalizedAtLastStep: Boolean

        do {
            normalizedAtLastStep = tryNormalize()
        } while (normalizedAtLastStep)

    }

    private fun tryNormalize(): Boolean {
        for (i in 0 until intervals.size) {
            if (i > 0) {
                if (intervals[i - 1].second >= intervals[i - 1].first) {
                    intervals.add(
                        min(intervals[i - 1].first, intervals[i].first) to max(
                            intervals[i - 1].second,
                            intervals[i].second
                        )
                    )
                    intervals.removeAt(i)
                    intervals.removeAt(i - 1)
                    intervals.sortWith { a, b -> a.first.compareTo(b.first) }
                }
                return true
            }
        }

        return false
    }

    fun withinIntervals(from: Long, to: Long): Boolean {

        for (interval in intervals) {
            if (from.betweenIncludingEnds(interval.first, interval.second) && to.betweenIncludingEnds(
                    interval.first,
                    interval.second
                )
            ) {
                return true
            }
        }

        return false
    }

    override fun toString(): String {
        return intervals.joinToString(" ") + " " + unfinishedIntervalAt
    }
}

fun Long.betweenIncludingEnds(from: Long, to: Long): Boolean {
    return this in from..to
}
