package org.konstantinafonin.adventofcode.year2025.day8

import common.Resources

//data class SpaceCoordinate(val x: Long, val y: Long, val z: Long) {
//    fun distanceTo(that: SpaceCoordinate): Long {
//        // don't need to calculate square root as comparison result won't change
//        val dx = x - that.x
//        val dy = y - that.y
//        val dz = z - that.z
//        return dx * dx + dy * dy + dz * dz  
//    }
//}
//
//val lineRegex = Regex("""(\d+),(\d+),(\d+)""")
//
//fun shortestDistance(first: List<SpaceCoordinate>, second: List<SpaceCoordinate>): Long {
//    var result = Long.MAX_VALUE
//    
//    for (i in first.indices) {
//        for (j in second.indices) {
//            val distance = first[i].distanceTo(second[j])
//            if (distance < result) {
//                result = distance
//            }
//        }
//    }
//    
//    return result
//}
//
//fun mergeNext(coordinates: MutableList<List<SpaceCoordinate>>) {
//    var shortestDistanceGlobally = Long.MAX_VALUE
//    var globalI: Int = -1
//    var globalJ: Int = -1
//
//    for (i in 0 until coordinates.size - 1) {
//        for (j in i + 1 until coordinates.size) {
//            val distance = shortestDistance(coordinates[i], coordinates[j])
//            if (distance < shortestDistanceGlobally) {
//                shortestDistanceGlobally = distance
//                globalI = i
//                globalJ = j
//            }
//        }
//    }
//
//    val newList = mutableListOf<SpaceCoordinate>()
//    newList.addAll(coordinates[globalI])
//    newList.addAll(coordinates[globalJ])
//
//    coordinates.removeAt(globalJ)
//    coordinates.removeAt(globalI)
//    coordinates.add(newList)
//    
//}
//
//fun main() {
//    val input = Resources.readLines("adventofcode/year2025/day8/test_input.txt")
//    
//    val coordinates = mutableListOf<List<SpaceCoordinate>>()
//    
//    for (line in input) {
//        val groups = lineRegex.matchEntire(line)!!.groupValues
//        coordinates.add(listOf(SpaceCoordinate(groups[1].toLong(), groups[2].toLong(), groups[3].toLong())))
//    }
//    
//    
//    for (i in 0 until 10) {
//        mergeNext(coordinates)
//        println(coordinates)
//        println(coordinates.size)
//    }
//    
//
//}