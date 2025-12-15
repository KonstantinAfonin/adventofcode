package org.konstantinafonin.adventofcode.year2025.day10.second

import org.apache.commons.math3.util.ArithmeticUtils.gcd
import org.konstantinafonin.adventofcode.year2025.day10.JoltageCondition
import org.konstantinafonin.adventofcode.year2025.day10.Wiring

typealias AugmentedMatrix = Array<LongArray>

fun toAugmentedMatrix(wirings: List<Wiring>, targetJoltageCondition: JoltageCondition): Array<LongArray> {
    val result = Array(targetJoltageCondition.size) { LongArray(wirings.size + 1) }

    for (wiringNumber in 0 until wirings.size) {
        for (wireNumber in 0 until wirings[wiringNumber].size) {
            val wire = wirings[wiringNumber][wireNumber]
            result[wire][wiringNumber] = 1
        }
    }

    for (i in 0 until targetJoltageCondition.size) {
        result[i][wirings.size] = targetJoltageCondition[i].toLong()
    }

    return result
}

fun AugmentedMatrix.toNiceString(): String {
    val result = StringBuffer()

    for (y in 0 until size) {

        result.append(this[y].joinToString("\t"))
        if (y < size - 1) {
            result.append('\n')
        }
    }

    return result.toString()
}

fun AugmentedMatrix.toReducedRowEchelonForm() {

    var normalizedRows = -1

    for (columnNumber in 0 until this[0].size - 1) {
        val currentRow = normalizedRows + 1

        val firstLeadingEntryInColumn = findFirstNonZeroBelow(columnNumber, normalizedRows)

        if (firstLeadingEntryInColumn != null) {
            if (firstLeadingEntryInColumn != currentRow) {
                this.swapRows(currentRow, firstLeadingEntryInColumn)
            }
            this.eliminateEntriesBelow(columnNumber, currentRow)
            normalizedRows++
        }
        // at this point, the current row in column is non-zero
    }

    for (rowNumber in this.size - 1 downTo 0) {
        var leadingIndex = -1

        for (x in 0 until this[0].size) {
            if (this[rowNumber][x] != 0L) {
                leadingIndex = x
                break
            }
        }

        if (leadingIndex > -1) {
            eliminateEntriesAbove(leadingIndex, rowNumber)
        }
    }
}

fun AugmentedMatrix.eliminateEntriesBelow(columnNumber: Int, belowRow: Int) {
    for (row in belowRow + 1 until this.size) {
        this.eliminateEntry(columnNumber, belowRow, row)
    }
}

fun AugmentedMatrix.eliminateEntriesAbove(columnNumber: Int, aboveRow: Int) {
    for (row in aboveRow - 1 downTo 0) {
        this.eliminateEntry(columnNumber, aboveRow, row)
    }
}

fun AugmentedMatrix.eliminateEntry(columnNumber: Int, eliminatorRow: Int, targetRow: Int) {
    val eliminatorRowCoefficient = this[eliminatorRow][columnNumber]

    if (this[targetRow][columnNumber] != 0L) {
        val targetRowCoefficient = this[targetRow][columnNumber]

        var eliminationMultiplier: Long
        var targetRowMultiplier: Long

        if (targetRowCoefficient % eliminatorRowCoefficient == 0L) {
            eliminationMultiplier = targetRowCoefficient / eliminatorRowCoefficient
            targetRowMultiplier = 1

        } else if (eliminatorRowCoefficient % targetRowCoefficient == 0L) {
            eliminationMultiplier = 1
            targetRowMultiplier = eliminatorRowCoefficient / targetRowCoefficient
        } else {
            eliminationMultiplier = targetRowCoefficient
            targetRowMultiplier = eliminatorRowCoefficient
        }

        this.addScalarMultiple(eliminatorRow, eliminationMultiplier * -1, targetRow, targetRowMultiplier)

        this.reduceByGcd(targetRow)
    }
}

fun AugmentedMatrix.reduceByGcd(rowNumber: Int) {
    
    if (this[rowNumber].all { it == 0L }) {
        return
    }
    
    val gcd = this[rowNumber].reduce { acc, value -> gcd(value, acc) }
    
    for (x in 0 until this[rowNumber].size) {
        this[rowNumber][x] /= gcd
    }

}

fun AugmentedMatrix.findFirstNonZeroBelow(columnNumber: Int, normalizedRows: Int): Int? {
    for (y in normalizedRows + 1 until this.size) {
        if (this[y][columnNumber] != 0L) {
            return y
        }
    }

    return null
}

fun AugmentedMatrix.swapRows(first: Int, second: Int) {
    val tmp = this[first].copyOf()
    this[first] = this[second]
    this[second] = tmp
}

fun AugmentedMatrix.addScalarMultiple(from: Int, fromMultiplier: Long, to: Int, toMultiplier: Long) {
    for (x in 0 until this[0].size) {
        this[to][x] = this[from][x] * fromMultiplier + this[to][x] * toMultiplier
    }
}