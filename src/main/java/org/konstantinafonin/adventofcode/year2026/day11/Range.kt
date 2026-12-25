package org.konstantinafonin.adventofcode.year2026.day11

// 2,3,4 ; 3, 2, 1

data class Range(val from: Long, val to: Long): Comparable<Range> {
    fun moreThan(value: Long): Range? {
        val newFrom = value + 1
        if (newFrom > to) return null
        return Range(newFrom, to)
    }

    fun lessThan(value: Long): Range? {
        val newTo = value - 1
        if (newTo < from) return null
        return Range(from, newTo)
    }

    fun shift(value: Long): Range {
        return Range(from + value, to + value)
    }

    fun negate(): Range {
        return Range(-to, -from)
    }

    fun size(): Long = to - from + 1
    
    override fun compareTo(other: Range): Int {
        return from.compareTo(other.from)
    }
}

fun merge(first: Range, second: Range): Range? {
    val pair =
        if (first > second) {
            second to first
        } else {
            first to second
        }

    if (pair.first.to + 1 < pair.second.from) return null

    return Range(pair.first.from, pair.second.to)
}

fun mergeAll(ranges: Set<Range>): Set<Range> {
    val sortedList = ranges.toMutableSet().sorted()

    val result = mutableSetOf<Range>()
    
    var to = 1
    
    var currentAccumulator = sortedList[0]
    
    while (to < sortedList.size) {
        val mergeWith = sortedList[to]
        val mergeResult = merge(currentAccumulator, mergeWith)
        if (mergeResult == null) {
            result.add(currentAccumulator)
            currentAccumulator = mergeWith
        } else {
            currentAccumulator = mergeResult
            to++
        }
    }
    
    result.add(currentAccumulator)
    
    return result
}

fun main() {
    println(mergeAll(setOf(Range(1L, 1L), Range(2L, 2L), Range(3, 5), Range(7, 10), Range(11, 12))))
    println(Range(3, 4).negate())
    println(Range(5, 7).shift(5))
    println(Range(100, 200).moreThan(149))
    println(Range(100, 200).lessThan(149))
}