package org.konstantinafonin.adventofcode.year2025.day8

import common.Resources

private data class Junction(val x: Long, val y: Long, val z: Long) {

    var memberOf: List<Junction>? = null
    var connectedTo: MutableList<Junction> = mutableListOf()

    fun distanceTo(that: Junction): Long {
        // don't need to calculate square root as comparison result won't change
        val dx = x - that.x
        val dy = y - that.y
        val dz = z - that.z

        return dx * dx + dy * dy + dz * dz
    }
}

private val lineRegex = Regex("""(\d+),(\d+),(\d+)""")

var lastConnectedI = -1
var lastConnectedJ = -1

private fun tryMergeNext(junctions: MutableList<Junction>, circuits: MutableList<List<Junction>>) {
    var shortestDistance = Long.MAX_VALUE
    var globalI: Int = -1
    var globalJ: Int = -1

    for (i in 0 until junctions.size - 1) {
        for (j in i + 1 until junctions.size) {
            val distance = junctions[i].distanceTo(junctions[j])
            if (distance < shortestDistance && !junctions[i].connectedTo.contains(junctions[j])) {
                shortestDistance = distance
                globalI = i
                globalJ = j
            }
        }
    }

    junctions[globalI].connectedTo.add(junctions[globalJ])
    junctions[globalJ].connectedTo.add(junctions[globalI])

    if (junctions[globalI].memberOf !== junctions[globalJ].memberOf) {
        val newCircuit = mutableListOf<Junction>()
        newCircuit.addAll(junctions[globalI].memberOf!!)
        newCircuit.addAll(junctions[globalJ].memberOf!!)

        circuits.remove(junctions[globalI].memberOf)
        circuits.remove(junctions[globalJ].memberOf)
        circuits.add(newCircuit)

        for (junction in newCircuit) {
            junction.memberOf = newCircuit
        }
        
        lastConnectedI = globalI
        lastConnectedJ = globalJ
    }
}

fun main() {
    
    val beginning = System.currentTimeMillis()
    
    val input = Resources.readLines("adventofcode/year2025/day8/input.txt")

    val junctions = mutableListOf<Junction>()
    val circuits = mutableListOf<List<Junction>>()

    for (line in input) {
        val groups = lineRegex.matchEntire(line)!!.groupValues
        val junction = Junction(groups[1].toLong(), groups[2].toLong(), groups[3].toLong())
        val list = listOf(junction)
        circuits.add(list)
        junction.memberOf = list
        junctions.add(junction)
    }


    do {
        tryMergeNext(junctions, circuits)
        circuits.sortWith { a, b ->
            b.size.compareTo(a.size)
        }
//        println(circuits)
//        println(circuits.size)
    } while (circuits.size > 1)
    
    val end = System.currentTimeMillis()
    
//    var result = 1L
//
//    for (i in 0 until 3) {
//        result *= circuits[i].size
//    }

    println(junctions[lastConnectedI].x * junctions[lastConnectedJ].x)

    println((end - beginning) / 1000)
}