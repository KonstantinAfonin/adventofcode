package common

typealias CharMatrix = Array<CharArray>

fun CharMatrix.ySize(): Int = size
fun CharMatrix.xSize(): Int = this[0].size

typealias StringMatrix = Array<Array<String>>

fun StringMatrix.ySize(): Int = size
fun StringMatrix.xSize(): Int = this[0].size

fun CharMatrix.hasCoordinate(coordinate: Coordinate) =
    coordinate.y >= 0 && coordinate.x >= 0 && coordinate.y < this.ySize() && coordinate.x < this.xSize()

fun StringMatrix.display(): String {
    val result = StringBuilder()

    for (y in 0..<ySize()) {
        for (x in 0..<xSize()) {
            result.append(this[y][x]).let { if (x < xSize() - 1) result.append("\t") }
        }
        if (y < ySize() - 1) result.append("\n")
    }
    return result.toString()
}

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