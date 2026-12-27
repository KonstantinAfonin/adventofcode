package common

typealias CharMatrix = Array<CharArray>

fun CharMatrix.ySize(): Int = size
fun CharMatrix.xSize(): Int = this[0].size

fun CharMatrix.hasCoordinate(coordinate: Coordinate) =
    coordinate.y >= 0 && coordinate.x >= 0 && coordinate.y < this.ySize() && coordinate.x < this.xSize()

fun CharMatrix.charAt(coordinate: Coordinate) = this[coordinate.y.toInt()][coordinate.x.toInt()]
fun CharMatrix.setAt(coordinate: Coordinate, char: Char) {
    this[coordinate.y.toInt()][coordinate.x.toInt()] = char
}

fun List<String>.toCharMatrix(): CharMatrix = Array(size = this.size) { index -> this[index].toCharArray() }

fun CharMatrix.findAll(char: Char): Set<Coordinate> {
    val result = mutableSetOf<Coordinate>()

    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            if (this[y][x] == char) {
                result.add(Coordinate(y, x))
            }
        }
    }

    return result
}

fun CharMatrix.display(customCoordinates: Map<Char, Set<Coordinate>> = mapOf()) {
    println(toDisplayString(customCoordinates))
}

fun CharMatrix.toDisplayString(customCoordinates: Map<Char, Set<Coordinate>> = mapOf()): String {
    
    val result = StringBuilder()
    
    for (y in 0..<ySize()) {
        val currentRow = StringBuilder()

        for (x in 0..<xSize()) {
            val currentCoordinate = Coordinate(y, x)
            val defaultChar = this.charAt(currentCoordinate)
            val customChar =
                customCoordinates.firstNotNullOfOrNull { (key, value) -> if (value.contains(currentCoordinate)) key else null }
            currentRow.append(customChar ?: defaultChar)
        }
        
        result.append(currentRow.append("\n"))
    }

    return result.toString()
}

typealias StringMatrix = Array<Array<String>>

fun StringMatrix.ySize(): Int = size
fun StringMatrix.xSize(): Int = this[0].size

fun StringMatrix.valueAt(y: Int, x: Int): String? =
    if (y < 0 || x < 0 || y >= ySize() || x >= xSize()) null else this[y][x]

fun StringMatrix.coordinateOf(value: String): Coordinate? {
    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            if (this[y][x] == value) {
                return Coordinate(y, x)
            }
        }
    }
    return null
}