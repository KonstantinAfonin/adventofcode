package org.konstantinafonin.adventofcode.year2026.day6

import common.StringMatrix
import common.valueAt
import common.xSize
import common.ySize
import kotlin.math.sqrt

fun grid(lines: Array<String>): Grid {
    val grid = Grid()

    for (line in lines) {
        grid.addLight(line.toLight())
    }
    return grid
}

private fun String.toLight(): Light {
    val dashPosition = indexOf("-")
    val from = substring(0, dashPosition)
    val to = substring(dashPosition + 1).split(",")
    return Light(from, to.toMutableSet())
}

class Grid {
    val lights: MutableMap<String, Light> = mutableMapOf()

    fun addLight(newLight: Light) {
        val lightFromGrid = lights.getOrDefault(newLight.number, newLight)

        for (neighborNumber in newLight.neighborNumbers) {
            val neighbor = lights.getOrDefault(neighborNumber, Light(neighborNumber, mutableSetOf()))

            neighbor.neighborNumbers.add(newLight.number)

            lights[neighborNumber] = neighbor
        }
        lightFromGrid.neighborNumbers.addAll(newLight.neighborNumbers)
        lights[newLight.number] = lightFromGrid
    }

    fun toMatrix(): Array<Array<String>> {
        val size = sqrt(lights.size.toDouble()).toInt()
        val result = Array(size) { Array(size) { "-1" } }

        val lightsCopy = mutableListOf<Light>()
        lightsCopy.addAll(lights.values)

        for (y in 0..<result.ySize()) {
            for (x in 0..<result.xSize()) {
                val neighborsInMatrix = result.neighborsAt(y, x)
                val light = lightsCopy.removeApplicableLight(neighborsInMatrix)!!
                result[y][x] = light.number
            }
        }

        return result
    }

    fun MutableList<Light>.removeApplicableLight(shouldHaveNeighbors: List<String>): Light? {
        var result: Light? = null

        for (light in this) {
            if (light.neighborNumbers.containsAll(shouldHaveNeighbors) && light.neighborNumbers.size <= 2 + shouldHaveNeighbors.size) {
                result = light
                break
            }
        }
        
        this.remove(result)
        return result
    }
}

fun StringMatrix.neighborsAt(y: Int, x: Int): List<String> {
    val result = mutableListOf<String>()
    valueAt(y - 1, x)?.let { result.add(it) }
    valueAt(y + 1, x)?.let { result.add(it) }
    valueAt(y, x + 1)?.let { result.add(it) }
    valueAt(y, x - 1)?.let { result.add(it) }
    return result.filter { it != "-1" }
}


class Light(val number: String, val neighborNumbers: MutableSet<String>) {
    override fun equals(other: Any?): Boolean {
        val otherLight = other as Light
        return otherLight.number == number
    }

    override fun hashCode(): Int {
        return number.hashCode()
    }

    override fun toString(): String = "number: $number,  neighbors: $neighborNumbers"
}