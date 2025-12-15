package org.konstantinafonin.adventofcode.year2025.day10

typealias Wiring = List<Int>
typealias JoltageCondition = List<Int>

val lineRegex = Regex("""\[(.+)] ((\([\d,]+\)\s)+)\{(.*)}""")

fun String.toWirings(): List<Wiring> {
    val wirings = mutableListOf<Wiring>()

    val wiringsStrings = this.trim().split(' ')

    for (wiringString in wiringsStrings) {
        wirings.add(wiringString.replace("(", "").replace(")", "").split(",").map { it.toInt() })
    }

    return wirings
}

fun Wiring.getMaxValue(targetJoltage: List<Int>): Int {
    var minValue = Integer.MAX_VALUE
    
    for (i in 0 until size) {
        
        val affectedJoltagePosition = this[i]

        val joltageValue = targetJoltage[affectedJoltagePosition]
        if (joltageValue < minValue) {
            minValue = joltageValue
        } 
    }
    
    return minValue
}