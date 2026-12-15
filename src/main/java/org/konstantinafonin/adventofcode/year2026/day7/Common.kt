package org.konstantinafonin.adventofcode.year2026.day7

import common.Coordinate
import common.div
import common.minus
import common.plus
import common.times

fun String.isAt(): Boolean = contains("at")
fun String.isFrom(): Boolean = contains("from")
fun String.isBetween(): Boolean = contains("between")

fun String.parseAt(): Coordinate = substringAfter("at ").toCoordinate()

fun String.parseFrom(): Pair<Coordinate, String> {
    val entries = split(" from ")
    val shift = entries[0].toCoordinate()

    return Pair(shift, entries[1])
}

fun String.parseBetween(): Pair<String, String> = substringAfter("between ").split(" and ").let { Pair(it[0], it[1]) }

fun String.toCoordinate(): Coordinate {
    val entries = split(",").map { it.toInt() }
    return Coordinate(entries[0], entries[1])
}

fun Set<String>.resolveWhateverPossible(): Pair<Map<String, Coordinate>, Set<String>> {
    var lines = this.toSet()

    val result = mutableMapOf<String, Coordinate>()

    var linesUnchanged = false

    while (!linesUnchanged) {
        var toRemove: String? = null
        var toSubstitute: Pair<String, Coordinate>? = null

        for (line in lines) {
            line.determineCoordinate()?.let {
                if (it.first.isCoordinate()) {
                    println("COORDINATE HERE ${it.first}")
                }
                result[it.first] = it.second
                toRemove = line
                toSubstitute = it
                break
            }
        }

        if (toRemove != null) {
            lines = lines.transformLines(toRemove, toSubstitute!!)
            // println("removing $toRemove")
        } else {
            linesUnchanged = true
        }
    }

    return Pair(result, lines)
}

fun String.determineCoordinate(): Pair<String, Coordinate>? {
    when {
        this.isAt() -> {
            return this.split(" is at ").let { Pair(it[0], it[1].toCoordinate()) }
        }

        this.toTriple().allCoordinates().size == 3 -> {
            throw RuntimeException("SOMETHING IS WRONG!!! $this")
        }

        this.isFrom() -> {
            val triple = fromAsTriple()

            val shift = triple.second.toCoordinate()

            return if (triple.first.isCoordinate()) {
                Pair(triple.third, triple.first.toCoordinate() - shift)
            } else if (triple.third.isCoordinate()) {
                Pair(triple.first, triple.third.toCoordinate() + shift)
            } else {
                null
            }
        }

        this.isBetween() -> {
            val triple = betweenAsTriple()

            if (triple.first.isCoordinate()) {
                return if (triple.second.isCoordinate()) {
                    Pair(triple.third, triple.first.toCoordinate() * 2 - triple.second.toCoordinate())
                    // 1,1 is between 2,2 and C
                } else if (triple.third.isCoordinate()) {
                    Pair(triple.second, triple.first.toCoordinate() * 2 - triple.third.toCoordinate())
                    // 1,1 is between B and 3,3
                } else if (triple.third == triple.second) {
                    Pair(triple.second, triple.first.toCoordinate())
                } else {
                    null
                }
            } else if (triple.second.isCoordinate()) {
                return if (triple.third.isCoordinate()) {
                    // A is between 1,1 and 3,3
                    Pair(triple.first, (triple.second.toCoordinate() + triple.third.toCoordinate()) / 2)
                } else if (triple.first == triple.third) {
                    Pair(triple.first, triple.second.toCoordinate())
                } else {
                    null
                }
            } else if (triple.third.isCoordinate() && triple.first == triple.second) {
                return Pair(triple.first, triple.third.toCoordinate())
            } else {
                return null
            }
        }
    }

    return null
}

fun String.toTriple(): Triple<String, String, String> =
    if (isBetween()) betweenAsTriple() else if (isFrom()) fromAsTriple() else throw RuntimeException("$this is ODD!!!")

fun String.fromAsTriple(): Triple<String, String, String> {
    this.split(" is ").let {
        val secondAndThird = it[1].split(" from ")
        return Triple(it[0], secondAndThird[0], secondAndThird[1])
    }
}

fun String.betweenAsTriple(): Triple<String, String, String> {
    this.split(" is between ").let {
        val secondAndThird = it[1].split(" and ")
        return Triple(it[0], secondAndThird[0], secondAndThird[1])
    }
}

fun Triple<String, String, String>.allCoordinates(): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()
    sequenceOf(first, second, third).forEach {
        if (it.isCoordinate()) {
            result.add(it.toCoordinate())
        }
    }
    return result
}

private fun Set<String>.transformLines(
    toRemove: String,
    toSubstitute: Pair<String, Coordinate>
): MutableSet<String> {
    val lines = toMutableSet()
    lines.remove(toRemove)
    val newLines = mutableSetOf<String>()
    for (line in lines) {
        newLines.add(line.substituteLocation(toSubstitute.first, toSubstitute.second.toFormat()))
    }

    return newLines
}

fun String.substituteLocation(location: String, substituteWith: String): String =
    " $this ".replace(" $location ", " $substituteWith ").trim()

fun String.isCoordinate() = contains(",")
fun Coordinate.toFormat(): String = "$y,$x"
