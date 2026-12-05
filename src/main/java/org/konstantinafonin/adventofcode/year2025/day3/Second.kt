package org.konstantinafonin.adventofcode.year2025.day3

import common.Resources
import kotlin.math.pow
import kotlin.math.roundToLong

fun main() {
    val lines = Resources.readLines("adventofcode/year2025/day3/input.txt")

    var result: Long = 0

    for (line in lines) {

        var indexOfFirstMax = -1
        var firstMax:Int

        var lineResult: Long = 0

        for (i in 11 downTo 0) {
            val pair = findMax(line, indexOfFirstMax + 1, line.length - i)
            indexOfFirstMax = pair.first
            firstMax = pair.second

            lineResult += firstMax * 10.0.pow((i).toDouble()).roundToLong()
        }

        println(lineResult)

        result += lineResult
    }

    println(result)
}

private fun findMax(line: String, start: Int, end: Int): Pair<Int, Int> {

    var max = Integer.MIN_VALUE

    var indexOfMax = -1

    for (i in start ..< end) {

        val asInt = line[i].digitToInt()

        if (asInt > max) {
            max = asInt
            indexOfMax = i
        }
    }

    return Pair(indexOfMax, max)
}