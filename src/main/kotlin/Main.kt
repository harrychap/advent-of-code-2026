import tasks.Task01
import tasks.Task02
import tasks.Task03
import tasks.Task04
import utils.timed

private val tasks = listOf(Task01, Task02, Task03, Task04)

fun main() {
    tasks.forEach { task ->
        println(task.javaClass)

        val partA = timed { task.partA() }
        val partB = timed { task.partB() }

        println("part A: ${partA.value}  (${partA.duration})")
        println("part B: ${partB.value}  (${partB.duration})")
        println("")
    }
}
