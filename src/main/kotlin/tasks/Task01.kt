package tasks

import utils.readInput

object Task01 : Task {

    override fun partA(): Int = parseInput().groupingBy { it }.eachCount().toList()
        .sortedByDescending { it.second }
        .take(3)
        .map { it.first.toInt() }
        .fold(1, Int::times)


    override fun partB(): Int = parseInput().groupingBy { it }.eachCount().toList()
        .sortedBy { it.second }
        .take(3)
        .map { it.first.toInt() }
        .fold(1, Int::times)

    private fun parseInput() =
        readInput("task01.txt").split("\n")
}