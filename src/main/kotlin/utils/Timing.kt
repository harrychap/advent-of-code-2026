package utils

import kotlin.time.Duration
import kotlin.time.measureTimedValue

data class Timed<T>(val value: T, val duration: Duration)

fun <T> timed(block: () -> T): Timed<T> {
    val (value, duration) = measureTimedValue(block)
    return Timed(value, duration)
}
