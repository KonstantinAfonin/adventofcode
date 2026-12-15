package adventofcode.year2026.day7.second

import common.Coordinate
import org.junit.Test
import org.konstantinafonin.adventofcode.year2026.day7.second.Equation
import org.konstantinafonin.adventofcode.year2026.day7.second.membersWith
import org.konstantinafonin.adventofcode.year2026.day7.second.prepareForSubtraction
import org.konstantinafonin.adventofcode.year2026.day7.second.variables
import kotlin.test.assertEquals

class SystemOfEquationsTest {

    val firstEquation = Equation(Coordinate(100, 500), mapOf("A" to 10, "B" to 15))
    val secondEquation = Equation(Coordinate(2, 400), mapOf("C" to 10, "D" to 15))
    val thirdEquation = Equation(Coordinate(300, 1), mapOf("A" to 3, "E" to 15))
    val system = setOf(
        firstEquation, secondEquation, thirdEquation,
    )

    @Test
    fun testVariables() {
        assertEquals(setOf("A", "B", "C", "D", "E"), system.variables())
    }

    @Test
    fun testMembersWith() {
        assertEquals(
            setOf(firstEquation, thirdEquation),
            system.membersWith("A")
        )
    }

    @Test
    fun testPrepareForSubtraction() {
        val result = prepareForSubtraction("A", firstEquation, thirdEquation)
        println(result)
    }
}