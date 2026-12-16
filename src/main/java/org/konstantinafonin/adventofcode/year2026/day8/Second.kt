package org.konstantinafonin.adventofcode.year2026.day8

fun main() {
    val position = 1244L + 100000000000000L
    val length = 16
    val seed = "hqrnpjkg"
    for (i in 0 ..< length) {
        print(characterAt(position + i - 1, seed))
    }
}

// 0 means seed
private fun Long.chunk(seed: String): Chunk {
    var chunkNumber = 0L
    val seedLength = seed.length

    do {
        val chunkEndPosition = seedLength + chunkNumber.triangularNumber() - 1
        if (chunkEndPosition >= this) {
            return if (chunkNumber == 0L) {
                Chunk(0, 0, seedLength - 1L)
            } else {
                Chunk(chunkNumber, chunkEndPosition - chunkNumber + 1, chunkEndPosition)
            }
        } else {
            chunkNumber++
        }
    } while (true)
}

fun characterAt(position: Long, seed: String): Char {
    var currentPosition = position
    var currentChunk: Chunk = position.chunk(seed)

    while (currentChunk.n > 0) {
        currentPosition = currentChunk.initialPositionOf(currentPosition)
        currentChunk = currentPosition.chunk(seed)
    }

    return seed[currentPosition.toInt()]
}

data class Chunk(val n: Long, val firstPosition: Long, val lastPosition: Long) {
    fun initialPositionOf(position: Long): Long {
        val shiftTowardsLast = lastPosition - position
        return n + shiftTowardsLast - 1
    }
}

private fun Long.triangularNumber(): Long {
    return if (this < 0)
        throw RuntimeException("can't calculate for $this")
    else if (this == 0L)
        0L
    else
        this * (this + 1) / 2
}