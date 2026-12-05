package org.konstantinafonin.adventofcode.year2025.day9

import common.Coordinate
import common.Resources
import kotlin.math.abs

fun main() {
    val lines = Resources.readLines("adventofcode/year2025/day9/input.txt")
    
    val coordinates = mutableListOf<Coordinate>()
    
    for (line in lines) {
        val coordinate = line.split(",").let { Coordinate(it[0].toInt(), it[1].toInt()) }
        coordinates.add(coordinate)
    }
    
    var maxArea = 0L
    
    for (i in 0 until coordinates.size - 1) {
        for (j in i + 1 until coordinates.size) {
            val currentArea = abs(coordinates[i].x - coordinates[j].x + 1) * abs(coordinates[i].y - coordinates[j].y + 1)
            if (currentArea > maxArea) {
                maxArea = currentArea
            }
        }
    }

    println(maxArea)
}