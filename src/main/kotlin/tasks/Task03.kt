package tasks

import utils.readInput

object Task03 : Task {
    private val treeSet = parseInput()
    private val size = maxOf(treeSet.maxOf { it.first }, treeSet.maxOf { it.second })

    override fun partA(): Int {
        var count = 0
        treeSet.forEach { tree ->
            repeat(size) { index ->
                val expandBy = index + 1
                if (tree.expand(expandBy).isValidSquare()) {
                    count++
                }
            }
        }
        return count
    }

    override fun partB(): Int {
        var count = 0
        for (x in 0..size) for (y in 0..size) {
            repeat(size) { index ->
                val expandBy = index + 1
                val expanded = Pair(x, y).expand(expandBy)
                if (expanded.isValidSquare()) {
                    count++
                }
                for (rotateBy in 1 until expandBy) {
                    if (expanded.rotate(rotateBy).isValidSquare()) count++
                }
            }
        }
        return count

    }

    private fun Pair<Int, Int>.expand(expandBy: Int): Square = Square(
        Pair(this.first, this.second),
        Pair(this.first + expandBy, this.second),
        Pair(this.first, this.second + expandBy),
        Pair(this.first + expandBy, this.second + expandBy)
    )

    private fun Square.rotate(rotateBy: Int): Square {
        return Square(
            Pair(this.topLeft.first + rotateBy, this.topLeft.second),
            Pair(this.topRight.first, this.topRight.second + rotateBy),
            Pair(this.bottomLeft.first, this.bottomLeft.second - rotateBy),
            Pair(this.bottomRight.first - rotateBy, this.bottomRight.second),
        )
    }


    private fun Square.isValidSquare() =
        topLeft in treeSet && topRight in treeSet && bottomLeft in treeSet && bottomRight in treeSet

    private data class Square(
        val topLeft: Pair<Int, Int>,
        val topRight: Pair<Int, Int>,
        val bottomLeft: Pair<Int, Int>,
        val bottomRight: Pair<Int, Int>
    )

    private fun parseInput() =
        readInput("task03.txt").split("\n").flatMapIndexed { y, row ->
            row.mapIndexedNotNull { x, char ->
                if (char == '#') {
                    Pair(x, y)
                } else {
                    null
                }
            }
        }.toSet()
}