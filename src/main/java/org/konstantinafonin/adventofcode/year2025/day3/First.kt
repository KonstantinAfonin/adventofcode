package org.konstantinafonin.adventofcode.year2025.day3

import common.Resources

fun main() {
    val lines = Resources.readLines("adventofcode/year2025/day3/input.txt")

    var result = 0

    for (line in lines) {
        val (indexOfMaxFirst, maxFirst) = findMax(line, 0, line.length - 1)
        val (_, maxSecond) = findMax(line, indexOfMaxFirst + 1, line.length)

        val lineResult = maxFirst * 10 + maxSecond

        println(lineResult)

        result += lineResult
    }

    println(result)
}

private fun findMax(line: String, start: Int, end: Int): Pair<Int, Int> {

    var max = Integer.MIN_VALUE

    var indexOfMax = -1

    for (i in start ..< end) {

        val asInt = String(charArrayOf(line[i])).toInt()

        if (asInt > max) {
            max = asInt
            indexOfMax = i
        }
    }

    return Pair(indexOfMax, max)
}