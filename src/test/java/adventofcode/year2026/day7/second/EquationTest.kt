package adventofcode.year2026.day7.second

import common.Coordinate
import org.junit.Test
import org.konstantinafonin.adventofcode.year2026.day7.second.Equation
import org.konstantinafonin.adventofcode.year2026.day7.second.toEquation
import kotlin.test.assertEquals


class EquationTest {

    @Test
    fun testToEquation() {
        assertEquals(
            Equation(Coordinate(100, 150), mapOf("A" to 1, "B" to -1)),
            "A is 100,150 from B".toEquation()
        )

        assertEquals(
            Equation(Coordinate(200, 1000), mapOf("A" to 1, "B" to 1)),
            "100,500 is between A and B".toEquation()
        )

        assertEquals(
            Equation(Coordinate(100, 500), mapOf("A" to 2, "B" to -1)),
            "A is between 100,500 and B".toEquation()
        )

        assertEquals(
            Equation(Coordinate(100, 500), mapOf("A" to 2, "B" to -1)),
            "A is between B and 100,500".toEquation()
        )
    }

    @Test
    fun testTimes() {
        val actual = Equation(Coordinate(100, 500), mapOf("B" to 1, "C" to 4)) * 2
        assertEquals(
            Equation(Coordinate(200, 1000), mapOf("B" to 2, "C" to 8)),
            actual
        )
    }

    @Test
    fun testPlus() {
        val actual = Equation(Coordinate(100, 500), mapOf("A" to 10, "B" to 20)) +
                Equation(Coordinate(200, 300), mapOf("A" to 15, "C" to 20))
        assertEquals(
            Equation(Coordinate(300, 800), mapOf("A" to 25, "B" to 20, "C" to 20)),
            actual
        )
    }

    @Test
    fun testReduce() {
        val actual = Equation(Coordinate(500, 150), mapOf("A" to 250, "B" to 300, "C" to 0)).reduce()
        assertEquals(
            Equation(Coordinate(10, 3), mapOf("A" to 5, "B" to 6)),
            actual
        )
    }

    @Test
    fun testToString() {
        assertEquals(
            "[100, 500] = + 10 * A - 5 * B",
            Equation(Coordinate(100, 500), mapOf("A" to 10, "B" to -5)).toString()
        )
    }
}
