package org.konstantinafonin.adventofcode.year2026.day1

import common.Resources
import java.util.SortedMap


fun main() {

    val idToNumber = mutableMapOf<String, Long>()

    val lines = Resources.readLines("adventofcode/year2026/day1/input.txt")
    lines.forEach {
        val number = idToNumber.getOrDefault(it, 0) + 1
        idToNumber[it] = number
    }

    val sortedIdToNumber = idToNumber.toSortedMap(
        { first, second ->
            val firstNumber = idToNumber[first]!!
            val secondNumber = idToNumber[second]!!
            if (firstNumber < secondNumber) 1 else -1
        }
    )
    val iterator = sortedIdToNumber.iterator()

    println("First output: ${sortedIdToNumber.calculateResult()}")
    println("Second output: ${sortedIdToNumber.reversed().calculateResult()}")
}

private fun SortedMap<String, Long>.calculateResult(): Long {
    val iterator = iterator()
    return iterator.next().longKey() * iterator.next().longKey() * iterator.next().longKey()
}
    

fun MutableMap.MutableEntry<String, Long>.longKey() = key.toLong()