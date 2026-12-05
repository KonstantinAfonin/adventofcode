package org.konstantinafonin.adventofcode.year2025.day6

enum class Operation { ADD, MULTIPLY }

data class Problem(
    val numbers: MutableList<String> = mutableListOf(),
    val operation: Operation
) {
    fun calculate(): Long {
        var result: Long = numbers.first().toLong()

        for (i in 1 until numbers.size) {
            when (operation) {
                Operation.ADD -> result += numbers[i].toLong()
                Operation.MULTIPLY -> result *= numbers[i].toLong()
            }
        }
        return result
    }
}