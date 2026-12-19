package common

val STEP_NORTH = Coordinate(-1, 0)
val STEP_SOUTH = Coordinate(1, 0)
val STEP_EAST = Coordinate(0, 1)
val STEP_WEST = Coordinate(0, -1)
val ALL_DIRECTIONS = setOf(STEP_NORTH, STEP_WEST, STEP_SOUTH, STEP_EAST)

operator fun Coordinate.plus(another: Coordinate) = Coordinate(y + another.y, x + another.x)
operator fun Coordinate.minus(another: Coordinate) = Coordinate(y - another.y, x - another.x)
operator fun Coordinate.div(divisor: Long) = Coordinate(y / divisor, x / divisor)
operator fun Coordinate.times(multiplier: Long) = Coordinate(y * multiplier, x * multiplier)