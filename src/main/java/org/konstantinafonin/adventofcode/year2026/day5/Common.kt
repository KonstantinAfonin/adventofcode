package org.konstantinafonin.adventofcode.year2026.day5

typealias ButtonFunction = (Long) -> Long

val BUTTON_ENTRY_REGEX = Regex("\\[([^\\[\\]]+)")
val APPEND_BUTTON_REGEX = Regex("\\d")

fun List<ButtonFunction>.result(): Long {
    var result: Long = 0
    for (buttonFunction in this) {
        result = buttonFunction(result)
    }
    return result
}

fun String.buttonLabels(): List<String> {
    val findResults = BUTTON_ENTRY_REGEX.findAll(this)

    val results = findResults.map { it.groupValues[1] }.toList()
    return results
}

fun String.toButtonFunction(): ButtonFunction {
    when {
        (APPEND_BUTTON_REGEX.matches(this)) -> {
            return { currentValue ->
                currentValue * 10 + this.toLong()
            }
        }

        (this.contains("*")) -> {
            return { currentValue ->
                currentValue * this.substring(1).toLong()
            }
        }

        (this.contains("/")) -> {
            return { currentValue ->
                currentValue / this.substring(1).toLong()
            }
        }

        (this.contains("->")) -> {
            return { currentValue ->
                val from = this[0]
                val to = this[3]
                currentValue.toString().replace(from, to).toLong()
            }
        }

        (this == "oct") -> {
            return { currentValue ->
                currentValue.toString(8).toLong()
            }
        }

        (this == "bksp") -> {
            return { currentValue ->
                currentValue / 10
            }
        }
    }
    throw RuntimeException("$this button doesn't fit any pattern")
}
