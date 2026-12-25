package org.konstantinafonin.adventofcode.year2026.day11

import common.Resources

enum class Sign(val coefficient: Long) { PLUS(1), MINUS(-1) }
enum class ComparisonOperator { MORE, LESS }

data class Condition(val operator: ComparisonOperator, val operand: Long) {
    fun fulfils(value: Long): Boolean {
        return if (this.operator == ComparisonOperator.MORE)
            value > this.operand
        else
            value < this.operand
    }

    fun fulfils(range: Range): Range? {
        return if (this.operator == ComparisonOperator.MORE)
            if (range.from > this.operand)
                range
            else
                range.moreThan(this.operand)
        else
            if (range.to < this.operand)
                range
            else
                range.lessThan(this.operand)
    }

    fun notFulfils(range: Range): Range? {
        return if (this.operator == ComparisonOperator.MORE)
            if (range.to <= this.operand)
                range
            else
                range.lessThan(this.operand + 1)
        else
            if (range.from >= this.operand)
                range
            else
                range.moreThan(this.operand - 1)
    }
}

data class Instruction(val accSign: Sign, val term: Long, val condition: Condition?)

fun readInstructions(resource: String): List<Instruction> {
    val lines = Resources.readLines(resource)
    val instructions = mutableListOf<Instruction>()

    lines.forEach {
        instructions.add(it.toInstruction())
    }

    return instructions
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