package org.konstantinafonin.adventofcode.year2026.day7

import common.Coordinate
import common.Resources
import common.plus

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day7/input.txt")

    val result = mutableMapOf<String, Coordinate>()

    val expressions = mutableMapOf<String, String>()

    for (line in lines) {
        val entries = line.split(" is ")
        expressions[entries[0]] = entries[1]
    }

    while (!result.contains("SHOVEL")) {
        for ((location, expression) in expressions) {
            when {
                expression.contains("at") -> {
                    result[location] = expression.substringAfter("at ").toCoordinate()
                    expressions.remove(location)
                    break
                }

                expression.contains("from") -> {
                    val entries = expression.split(" from ")
                    val fromLocation = entries[1]
                    if (result.containsKey(fromLocation)) {
                        val shift = entries[0].toCoordinate()
                        val coordinate = result[fromLocation]!! + shift
                        result[location] = coordinate
                        expressions.remove(location)
                        break
                    }
                }

                expression.contains("between") -> {
                    val entries = expression.substringAfter("between ").split(" and ")
                    val firstCoordinate = result[entries[0]]
                    val secondCoordinate = result[entries[1]]
                    if (firstCoordinate != null && secondCoordinate != null) {
                        val betweenCoordinate = Coordinate(
                            (firstCoordinate.y + secondCoordinate.y) / 2,
                            (firstCoordinate.x + secondCoordinate.x) / 2
                        )
                        result[location] = betweenCoordinate
                        expressions.remove(location)
                        break
                    }
                }
            }
        }
    }

    println(expressions)
    println(result)
    println(result["SHOVEL"])
}

fun String.toCoordinate(): Coordinate {
    val entries = split(",").map { it.toInt() }
    return Coordinate(entries[0], entries[1])
}