package org.konstantinafonin.adventofcode.year2025.day1

import common.Resources
import kotlin.math.abs

fun main() {
    val inputLines = Resources.readLines("adventofcode/year2025/day1/input.txt")

    var currentPosition = 50
    var result = 0

    for (line in inputLines) {
        val match = entryRegex.matchEntire(line)!!
        val side = match.groupValues[1]
        val amount = match.groupValues[2].toInt()

        for (i in 0 until amount) {

            when (side) {
                "L" -> currentPosition--
                "R" -> currentPosition++
            }

            if (abs (currentPosition) == 100) currentPosition = 0

            if (currentPosition == 0) {
                result++
            }
        }
    }

    println(result)
}

//val rotation = if (side == "L") amount * -1 else amount
//
//val denormalizedPosition = currentPosition + rotation
//currentPosition = denormalizedPosition % 100
//
//if (abs(denormalizedPosition) > 100) {
//    result += abs(denormalizedPosition) / 100
//    if (denormalizedPosition % 100 == 0) {
//        result--
//    }
//}
//
//if (currentPosition == 0) {
//    result++
//}
