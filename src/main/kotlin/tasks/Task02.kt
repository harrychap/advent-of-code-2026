package tasks

import utils.readInput
import kotlin.collections.groupingBy

object Task02 : Task {
    val colourList = "roygbv".toCharArray()

    override fun partA(): Int = calculate(parseInput())

    override fun partB(): Int {
        val charCount = parseInput().toList().groupingBy { it }.eachCount()
        val order = "rvbgyo".filter { charCount.keys.contains(it) }.toCharArray()
        val sorted = order.joinToString("") {
            it.toString().repeat(charCount.getValue(it))
        }
        return calculate(sorted.toCharArray())
    }

    private fun calculate(chars: CharArray): Int {
        var currentIndex = 0
        return chars.sumOf { operation ->
            val next = colourList.indexOf(operation)
            val distance = next - currentIndex
            val count = if (distance <= 0) {
                (colourList + colourList).indexOfLast { it == operation } - currentIndex
            } else {
                distance
            }

            currentIndex = next
            count
        }
    }

    private fun parseInput() =
        readInput("task02.txt").toCharArray()
}