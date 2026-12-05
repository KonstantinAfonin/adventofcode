package org.konstantinafonin.adventofcode.year2026.day4

import common.Resources

fun main() {
    val barcode = Resources.readLines("adventofcode/year2026/day4/input.txt").joinToString("")
    println(barcode)
    println(barcode.minCostOfPrint())
}