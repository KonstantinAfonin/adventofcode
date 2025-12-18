package org.konstantinafonin.adventofcode.year2025.day12

import common.Coordinate
import common.Resources

private val shapeNumberRegex = Regex("""\d:""")
private val christmasEveRegex = Regex("""(\d+)x(\d+): (.+)""")

data class ChristmasEve(val areaWidth: Int, val areaHeight: Int, val expectedPresents: Map<Int, Int>)

class Input {
    companion object {
        fun getInput(fileName: String): Pair<Map<Int, Shape>, List<ChristmasEve>> {
            val input = Resources.readLines("adventofcode/year2025/day12/$fileName")
            
            val shapesMap = mutableMapOf<Int, Shape>()
            
            var currentLineNumber = 0
            
            while (shapeNumberRegex.matches(input[currentLineNumber])) {
                val shapeNumber = getShapeNumber(input[currentLineNumber])
                
                val shapeLines = mutableListOf<String>()
                currentLineNumber++
                while (input[currentLineNumber].trim() != "") {
                    shapeLines.add(input[currentLineNumber])
                    currentLineNumber++
                }
                
                val shape = getShape(shapeLines)

                println(shape.toNiceString())
                
                shapesMap[shapeNumber] = shape
                currentLineNumber++
            }
            
            val christmasEves = mutableListOf<ChristmasEve>()
            
            for (i in currentLineNumber until input.size) {

                val groupValues = christmasEveRegex.matchEntire(input[i].trim())!!.groupValues
                val width = groupValues[1].toInt()
                val height = groupValues[2].toInt()
                
                val presentsWishes: Map<Int, Int> = 
                    groupValues[3].
                    split(" ").
                    let { it.mapIndexed { index, value -> index to value.toInt() } }.
                    toMap()

                val christmasEve = ChristmasEve(width, height, presentsWishes)

                println(christmasEve)
                christmasEves.add(christmasEve)
            }
            
            return shapesMap to christmasEves
        } 
    }
}

private fun getShape(input: List<String>): Shape {
    val result = mutableSetOf<Coordinate>()
    
    for (y in 0 until input.size) {
        for (x in 0 until input[0].length) {
            if (input[y][x] == '#') {
                result.add(Coordinate(y, x))
            }
        }
    }
    
    return result
}

private fun getShapeNumber(line: String): Int {
    return line.take(1).toInt()
}