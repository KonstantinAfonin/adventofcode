package org.konstantinafonin.adventofcode.year2025.day12

import common.Coordinate
import kotlin.math.max
import kotlin.math.min

typealias Shape = Set<Coordinate>

fun Shape.rotateClockwise(): Shape {
    return transform { coordinate, shape-> Coordinate(coordinate.x, shape.maxY() - coordinate.y) }
}

fun Shape.flipAcrossX(): Shape {
    return transform { coordinate, shape -> Coordinate(coordinate.y, shape.maxX() - coordinate.x) }
}

private fun Shape.transform(coordinateTransformer: (Coordinate, Shape) -> Coordinate): Shape {
    val result = mutableSetOf<Coordinate>()

    for (coordinate in this) {
        result.add(coordinateTransformer(coordinate, this))
    }

    result.normalize()
    return result
}

fun Shape.perimeter(): Shape {
    val result = mutableSetOf<Coordinate>()
    
    for (coordinate in this) {
        val newCoordinates = coordinate.immediateArea().filter { c -> !this.contains(c) }
        result.addAll(newCoordinates)
    }
    
    return result
}

fun Coordinate.immediateArea(): Shape {
    val result = mutableSetOf<Coordinate>()
    result.add(this.add(Coordinate.STEP_NORTH).add(Coordinate.STEP_WEST))
    result.add(this.add(Coordinate.STEP_NORTH))
    result.add(this.add(Coordinate.STEP_NORTH).add(Coordinate.STEP_EAST))
    result.add(this.add(Coordinate.STEP_WEST))
    result.add(this.add(Coordinate.STEP_WEST).add(Coordinate.STEP_SOUTH))
    result.add(this.add(Coordinate.STEP_SOUTH))
    result.add(this.add(Coordinate.STEP_SOUTH).add(Coordinate.STEP_EAST))
    result.add(this.add(Coordinate.STEP_EAST))
    
    return result
}

fun Shape.normalize(): Shape {
    val minY = minY()
    val minX = minX()
    
    val newShape = mutableSetOf<Coordinate>()
    
    if (minY != 0L || minX != 0L) {
        for (coordinate in this) {
            newShape.add(Coordinate(coordinate.y - minY, coordinate.x - minX))
        }
    } else {
        return this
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

fun Shape.tryAttachWithoutIntersection(that: Shape, thisCoordinate: Coordinate, atThatCoordinate: Coordinate): Shape? {
    val result = mutableSetOf<Coordinate>()
    
    val delta = Coordinate(atThatCoordinate.y - thisCoordinate.y, atThatCoordinate.x - thisCoordinate.x)
    
    for (coordinate in this) {
        
        val newCoordinate = coordinate.add(delta)
        
        if (that.contains(newCoordinate)) {
            return null
        }
        
        result.add(newCoordinate)
    }
    
    result.addAll(that)
    
    return result.normalize()
}

fun Shape.isSame(that: Shape): Boolean {
    val allPositionsOfThat = that.getAllPositions()
    return allPositionsOfThat.contains(this)
}

fun Shape.getAllPositions(): Set<Shape> {
    val result = mutableSetOf<Shape>()
    var position = this
    result.add(position)

    (0 .. 2).forEach { _ ->
        position = position.rotateClockwise()
        result.add(position)
    }
    
    position = position.flipAcrossX()
    result.add(position)

    (0 .. 2).forEach { _ ->
        position = position.rotateClockwise()
        result.add(position)
    }
    
    return result
}

fun Shape.toNiceString(): String {

    val result = StringBuilder()

    val maxX = maxX()
    val maxY = maxY()

    for (x in 0 .. maxX) {
        for (y in 0 .. maxY) {
            if (contains(Coordinate(y, x))) {
                result.append("#")
            } else {
                result.append(".")
            }
        }
        result.append("\n")
    }

    return result.toString()
}
