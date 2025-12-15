package org.konstantinafonin.adventofcode.year2025.day10.second

import java.security.InvalidParameterException
import kotlin.math.abs

class Equation(val augmentedMatrix: AugmentedMatrix, val rowNumber: Int) {
    
    val ownCoefficient: Long
    val freeCoefficients: Map<Int, Long>
    val leftHandSide: Long
    
    init {

        val leadingIndex = getLeadingIndex(augmentedMatrix[rowNumber])
        val row = augmentedMatrix[rowNumber]
        
        ownCoefficient = row[leadingIndex]
        
        val freeCoefficientsMutable = mutableMapOf<Int, Long>()
        
        for (i in leadingIndex + 1 until row.size - 1) {
            if (row[i] != 0L) {
                freeCoefficientsMutable[i] = row[i]
            }
        }
        
        
        
        freeCoefficients = freeCoefficientsMutable
        leftHandSide = row.last()
    }
    
    private fun getLeadingIndex(matrixLine: LongArray): Int {
        for (i in 0 until matrixLine.size) {
            if (matrixLine[i] != 0L) return i
        }
        throw InvalidParameterException("all values are zeros in $rowNumber row in ${augmentedMatrix.toNiceString()}")
    }

    override fun toString(): String {
        
        val freeCoefficientsStrings = mutableListOf<String>()
        
        for (freeCoefficient in freeCoefficients) {
            freeCoefficientsStrings.add("x${freeCoefficient.key} * ${-1 * freeCoefficient.value}")
        }
        
        return "x = (${freeCoefficientsStrings.joinToString(" + ")}${if (leftHandSide > 0) " + " else " - "}${abs(leftHandSide)}) / $ownCoefficient"
    }
    
    fun getFreeIndexes(): Set<Int> {
        return freeCoefficients.keys
    }
    
    fun calculate(freeValues: Map<Int, Long>): Long? {
        var freePart = 0L
        
        for (freeCoefficient in freeCoefficients) {
            val freeValue = freeValues[freeCoefficient.key]!!
            freePart += freeValue * freeCoefficient.value
        }
        
        val dividend = leftHandSide - freePart

        return if (dividend % ownCoefficient == 0L) {
            dividend / ownCoefficient
        } else {
            null
        }
    }
}