package org.konstantinafonin.adventofcode.year2025.day12

import common.Coordinate
import kotlin.math.max
import kotlin.math.min

typealias Shape = Set<Coordinate>

fun main() {
    val shape = setOf(Coordinate(1, 1), Coordinate(2, 2), Coordinate(2, 3))
    println(shape.normalize())
}

fun Shape.rotateClockwise(): Shape {
    return transform { coordinate, shape-> Coordinate(coordinate.x, shape.maxY() - coordinate.y) }
}

fun Shape.flipAcrossX(): Shape {
    return transform { coordinate, shape -> Coordinate(coordinate.y, shape.maxX() - coordinate.x) }
}

private fun Shape.transform(coordinateTransformer: (Coordinate, Shape) -> Coordinate): Shape {
    val result = mutableSetOf<Coordinate>()

    val maxY = maxY()
    val maxX = maxX()

    for (coordinate in this) {
        result.add(coordinateTransformer(coordinate, this))
    }

    result.normalize()

    return result
}

fun Shape.normalize(): Shape {
    val minY = minY()
    val minX = minX()
    
    val newShape = mutableSetOf<Coordinate>()
    
    if (minY != 0L && minX != 0L) {
        for (coordinate in this) {
            newShape.add(Coordinate(coordinate.x - minX, coordinate.y - minY))
        }
    }
    return newShape
}

fun Shape.minX(): Long {
    return this.foldToMin(Coordinate::x)
}

fun Shape.maxX(): Long {
    return this.foldToMax(Coordinate::x)
}

fun Shape.minY(): Long {
    return this.foldToMin(Coordinate::y)
}

fun Shape.maxY(): Long {
    return this.foldToMax(Coordinate::y)
}

private fun Shape.foldToMin(coordinateLens: (Coordinate) -> Long): Long {
    return this.fold(Long.MAX_VALUE) { acc, coordinate -> min(acc, coordinateLens(coordinate)) }
}

private fun Shape.foldToMax(coordinateLens: (Coordinate) -> Long): Long {
    return this.fold(0) { acc, coordinate -> max(acc, coordinateLens(coordinate)) }
}

fun Shape.toNiceString(): String {

    val result = StringBuilder()

    val maxX = maxX()
    val maxY = maxY()

    for (x in 0 .. maxX()) {
        for (y in 0 .. maxY()) {
            if (contains(Coordinate(x, y))) {
                result.append("#")
            } else {
                result.append(".")
            }
        }
        result.append("\n")
    }

    return result.toString()
}
