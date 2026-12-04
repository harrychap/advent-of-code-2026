package tasks

import utils.readInput


object Task04 : Task {

    override fun partA(): Int {
        var count = 0
        parseInput().forEach { line ->
            val chars = line.mapIndexed { index, ch -> index to ch }.filter { it.second != '?' }.toMap()
            for (steps in 1..line.length) {
                val validSubset = chars.all { (start, targetChar) ->
                    (start..line.length step steps).all {
                        chars[it] == null || chars[it] == targetChar
                    }
                }

                if (validSubset) {
                    count += steps
                    break
                }
            }
        }
        return count
    }

    override fun partB(): Int {
        var count = 0
        val line = parseInput().joinToString("")
        val chars = line.mapIndexed { index, ch -> index to ch }.filter { it.second != '?' }.toMap()
        for (steps in 1..line.length) {
            val validSubset = chars.all { (start, targetChar) ->
                (start..line.length step steps).all {
                    chars[it] == null || chars[it] == targetChar
                }
            }

            if (validSubset) {
                count += steps
                break
            }

        }
        return count
    }

    private fun parseInput() =
        readInput("task04.txt").split("\n")
}