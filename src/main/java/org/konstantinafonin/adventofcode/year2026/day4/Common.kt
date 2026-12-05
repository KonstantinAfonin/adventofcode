package org.konstantinafonin.adventofcode.year2026.day4

val COLORS = "roygbv"
val ILLEGIBLE = '?'

//fun String.findMinCost(): Int {
//    var result = Int.MAX_VALUE
//
//    if (this.indexOf(ILLEGIBLE) > -1) {
//        for (color in COLORS) {
//            val localMinCost = this.replaceFirst('?', color).findMinCost()
//            if (localMinCost < result) {
//                result = localMinCost
//            }
//        }
//
//        return result
//    } else {
//        return minCostOfPrint()
//    }
//}

fun String.minCostOfPrint(): Int {
    for (i in 1..this.length) {
        if (this.canConsistOfPattern(this.substring(0, i))) {
            return i
        }
    }
    return this.length
}

private fun String.equalsIgnoreIllegible(other: String): Boolean {
    for ((i, element) in this.withIndex()) {
        if (element == ILLEGIBLE || other[i] == ILLEGIBLE) {
            continue
        } else {
            if (element != other[i]) {
                return false
            }
        }
    }

    return true
}

fun String.repeatWithin(length: Int): String {
    val result = StringBuilder()

    while (result.length < length) {
        result.append(this)
    }

    return result.substring(0, length)
}