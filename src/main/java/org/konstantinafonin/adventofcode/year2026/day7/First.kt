package org.konstantinafonin.adventofcode.year2026.day7

import common.Resources

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day7/input.txt")

    val result = lines.toSet().resolveWhateverPossible()

    println(result.first["SHOVEL"])
}
