package org.konstantinafonin.adventofcode.year2025.day11

fun parseInputLine(line: String): Pair<String, Set<String>> {
    return line.split(":").let { it -> it[0].trim() to it[1].trim() }.let { it.first to it.second.split(" ").toSet() }
}