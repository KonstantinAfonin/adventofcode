package org.konstantinafonin.adventofcode.year2025.day1

import common.Resources

val entryRegex = Regex("""([RL])(\d+)""")

fun main() {
    val inputLines = Resources.readLines("adventofcode/year2025/day1/input.txt")

    var currentPosition = 50
    var result = 0

    for (line in inputLines) {
        val match = entryRegex.matchEntire(line)!!
        val side = match.groupValues[1]
        val amount = match.groupValues[2].toInt()

        currentPosition = (currentPosition + if (side == "L") amount * -1 else amount) % 100

        if (currentPosition == 0) {
            result ++
        }
    }

    println(result)
}