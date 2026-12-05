package org.konstantinafonin.adventofcode.year2025.day5

import common.Resources

fun main() {
    val input = Resources.readLines("adventofcode/year2025/day5/input.txt")

    val freshIngredients = mutableMapOf<Long, Long>()
    val candidates = mutableSetOf<Long>()
    for (line in input) {
        if (line == "") continue
        val parts = line.split("-")

        val leftLong = parts[0].toLong()

        if (parts.size == 2) {
            val rightLong = parts[1].toLong()


            if (freshIngredients.contains(leftLong)) {
                val currentRight = freshIngredients[leftLong]!!
                if (currentRight < rightLong) {
                    freshIngredients[leftLong] = rightLong
                }
            } else {
                freshIngredients[leftLong] = rightLong
            }
        } else {
            candidates.add(leftLong)
        }
    }

    var result = 0

    for (fresh in candidates) {
        if (isFresh(freshIngredients, fresh)) {
            result++
        }
    }

    println(freshIngredients)
    println(candidates)

    println(result)
}

fun isFresh(freshIngredients: Map<Long, Long>, candidate: Long): Boolean {
    for (rangeStart in freshIngredients.keys) {
        if (candidate >= rangeStart && candidate <= freshIngredients[rangeStart]!!) {
            return true
        }
    }

    return false
}