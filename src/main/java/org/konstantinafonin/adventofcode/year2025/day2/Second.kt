package org.konstantinafonin.adventofcode.year2025.day2

import common.Resources

fun main() {
    val input = String(Resources.readBytes("adventofcode/year2025/day2/input.txt"))
    val ranges = input.split(",")

    var result: Long = 0

    for (range in ranges) {
        val (start, end) = range.split("-")

        for (i in start.toLong() ..end.toLong()) {
            if (!isValid(i)) {
                result += i
            }
        }
    }

    println(result)
}

private fun isValid(value: Long): Boolean {
    val asString = value.toString()

    val length = asString.length
    for (i in 1 ..<length) {
        if (length % i == 0) {
            val chunks = asString.chunked(i)
            if (chunks.all{it == chunks.first()}) return false
        }
    }
    return true
}