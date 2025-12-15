package org.konstantinafonin.adventofcode.year2025.day10.second

import org.junit.Test
import kotlin.test.assertEquals

class AugmentedMatrixTest {
    @Test
    fun testToRowEchelonForm() {
        val expectedRref: AugmentedMatrix = arrayOf(
            longArrayOf(-14, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 3, 18),
            longArrayOf(0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -78),
            longArrayOf(0, 0, -14, 0, 0, 0, 0, 0, 0, 0, -19, -15, -678),
            longArrayOf(0, 0, 0, 14, 0, 0, 0, 0, 0, 0, 1, 3, 214),
            longArrayOf(0, 0, 0, 0, -14, 0, 0, 0, 0, 0, 11, 5, 296),
            longArrayOf(0, 0, 0, 0, 0, -7, 0, 0, 0, 0, -5, -1, -132),
            longArrayOf(0, 0, 0, 0, 0, 0, -7, 0, 0, 0, 4, 5, -908),
            longArrayOf(0, 0, 0, 0, 0, 0, 0, 7, 0, 0, 3, 2, 166),
            longArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, -2),
            longArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 0, 14, -3, 19, 408)
        )

        val actualRref: AugmentedMatrix = arrayOf(
            longArrayOf(0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 242),
            longArrayOf(1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 216),
            longArrayOf(0, 1, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 84),
            longArrayOf(1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 72),
            longArrayOf(1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 1, 1, 65),
            longArrayOf(1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 243),
            longArrayOf(1, 1, 1, 0, 1, 0, 0, 0, 1, 0, 1, 0, 63),
            longArrayOf(1, 1, 1, 0, 0, 0, 1, 0, 1, 1, 1, 1, 243),
            longArrayOf(1, 1, 0, 1, 0, 1, 0, 0, 1, 1, 1, 1, 99),
            longArrayOf(1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 256)
        )

        actualRref.toReducedRowEchelonForm()

        assertEquals(expectedRref.toNiceString(), actualRref.toNiceString())
    }
}