package common

operator fun Coordinate.plus(another: Coordinate) = Coordinate(y + another.y, x + another.x)
operator fun Coordinate.minus(another: Coordinate) = Coordinate(y - another.y, x - another.x)
operator fun Coordinate.div(divisor: Long) = Coordinate(y / divisor, x / divisor)
operator fun Coordinate.times(multiplier: Long) = Coordinate(y * multiplier, x * multiplier)