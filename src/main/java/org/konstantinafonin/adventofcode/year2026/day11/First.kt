package org.konstantinafonin.adventofcode.year2026.day11

import common.Resources

fun main() {
    val lines = Resources.readLines("adventofcode/year2026/day11/input.txt")
    val instructions = mutableListOf<Instruction>()

    lines.forEach { 
        instructions.add(it.toInstruction())
    }
    
    val initialAcc = 2026L
    val result = instructions.fold(initialAcc) { acc, instruction -> instruction.calculate(acc) }

    println(result)
}

fun String.toInstruction(): Instruction {
    val instruction = this.substring(6)
    val parts = instruction.split(" if ")
    
    val expression = parts[0]
    val condition = if (parts.size > 1) {
        val conditionString = parts[1]
        val signChar = parts[1][4]
        val comparisonOperator = if (signChar == '>') {
            ComparisonOperator.MORE
        } else {
            ComparisonOperator.LESS
        }
        val operand = conditionString.substring(6).toLong()
        Condition(comparisonOperator, operand)
    } else null
    
    return if (expression.startsWith("acc")) {
        val term = expression.substringAfter("acc + ").toLong()
        Instruction(Sign.PLUS, term, condition)
    } else {
        val term = expression.substringBefore(" - acc").toLong()
        Instruction(Sign.MINUS, term, condition)
    }
}

enum class Sign(val coefficient: Long) { PLUS(1), MINUS(-1) }
enum class ComparisonOperator { MORE, LESS }

data class Condition(val operator: ComparisonOperator, val operand: Long)
data class Instruction(val accSign: Sign, val term: Long, val condition: Condition?) {
    fun calculate(acc: Long): Long {
        val performOperation = if (condition != null) {
            if (condition.operator == ComparisonOperator.MORE) acc > condition.operand
            else acc < condition.operand
        } else true

        return if (performOperation) {
            acc * accSign.coefficient + term
        } else {
            acc
        }
    }
}

