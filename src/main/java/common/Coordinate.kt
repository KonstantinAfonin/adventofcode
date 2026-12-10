package common

operator fun Coordinate.plus(another: Coordinate) = Coordinate(y + another.y, x + another.x)
operator fun Coordinate.minus(another: Coordinate) = Coordinate(y - another.y, x - another.x)