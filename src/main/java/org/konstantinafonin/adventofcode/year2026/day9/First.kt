package org.konstantinafonin.adventofcode.year2026.day9

import common.*


fun main() {
    val matrix: CharMatrix = Resources.readCharMatrix("adventofcode/year2026/day9/test_input.txt")
    Output.write(matrix, System.out)
    val deduceableCoordinates = matrix.constructEverythingDeduceable()
    println("DEDUCING!!!")
    Output.write(matrix, System.out)
    println(deduceableCoordinates)
    println(deduceableCoordinates.size)
    println(matrix.price())
}