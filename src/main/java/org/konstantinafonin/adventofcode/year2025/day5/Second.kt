package org.konstantinafonin.adventofcode.year2025.day5

import common.Resources
import kotlin.math.max
import kotlin.math.min

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day5/input.txt")

    val ranges = mutableListOf<Pair<Long, Long>>()

    for (line in input) {
        if (line.isEmpty()) break

        val rangeAsString = line.split("-")
        val left = rangeAsString[0].toLong()
        val right = rangeAsString[1].toLong()

        ranges.add(left to right)
    }

    println(ranges)

    var merged: Boolean

    do {
        merged = tryMerge(ranges)
        println(ranges)
    } while (merged)

    var result = 0L

    for (range in ranges) {
        result += range.second - range.first + 1
    }

    println(result)
}

fun tryMerge(ranges: MutableList<Pair<Long, Long>>): Boolean {
    for (i in 0 until ranges.size) {
        for (j in i + 1 until ranges.size) {
            val firstRange = ranges[i]
            val secondRange = ranges[j]

            if (firstRange intersects secondRange) {
                val merged = firstRange merge secondRange
                ranges.remove(firstRange)
                ranges.remove(secondRange)
                ranges.add(merged)

                return true
            }
        }
    }

    return false
}

infix fun Pair<Long, Long>.intersects(that: Pair<Long, Long>): Boolean {
    return this.first between that || this.second between that || that.first between this || that.second between this
}

private infix fun Long.between(that: Pair<Long, Long>): Boolean {
    return this >= that.first && this <= that.second
}

infix fun Pair<Long, Long>.merge(that: Pair<Long, Long>): Pair<Long, Long> {
    return min(this.first, that.first) to max(this.second, that.second)
}