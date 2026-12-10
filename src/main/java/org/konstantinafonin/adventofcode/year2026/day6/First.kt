package org.konstantinafonin.adventofcode.year2026.day6

import common.Resources

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day6/input.txt")

    val grid = grid(lines)

    println(grid.lights.size)
    
    while (grid.lights.size > 1) {
        val outerLayer = grid.getOuterLayer()
        outerLayer.forEach { grid.removeLight(it) }
    }

    println(grid.lights)
}

fun Grid.getOuterLayer(): List<Light> {
    return lights.values.filter { light ->
        light.neighborNumbers.size < 4
    }
}

fun Grid.removeLight(light: Light) {
    lights.remove(light.number)

    for (neighborNumber in light.neighborNumbers) {
        lights[neighborNumber]?.neighborNumbers?.remove(light.number)
    }
}