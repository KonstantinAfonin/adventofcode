package common

typealias CharMatrix = Array<CharArray>

fun CharMatrix.ySize(): Int = size
fun CharMatrix.xSize(): Int = this[0].size