package tasks

import utils.readInput

object Task02 : Task {
    val colourList = "roygbv".toCharArray()

    override fun partA(): Int = calculate(parseInput())

    override fun partB(): Int {
        val order = "rvbgyo"
        val sorted = parseInput().toList().sortedBy { order.indexOf(it) }.toCharArray()
        return calculate(sorted)
    }

    private fun calculate(chars: CharArray): Int {
        var currentIndex = 0
        return chars.sumOf { operation ->
            val next = colourList.indexOf(operation)
            val distance = next - currentIndex
            currentIndex = next
            if (distance > 0) {
                distance
            } else {
                distance + colourList.count()
            }
        }
    }

    private fun parseInput() =
        readInput("task02.txt").toCharArray()
}