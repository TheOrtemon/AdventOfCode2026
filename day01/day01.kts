import java.io.File

val PROD = true
val testInput =
    "57\n" +
    "57\n" +
    "55\n" +
    "57\n" +
    "76\n" +
    "78\n" +
    "57\n" +
    "45\n" +
    "43\n" +
    "78\n" +
    "43\n" +
    "76\n" +
    "43\n" +
    "78\n" +
    "57\n" +
    "45\n" +
    "57\n" +
    "76\n" +
    "43\n" +
    "43\n" +
    "76"

val lines = if (PROD) File("input.txt").readLines() else testInput.lines()

var res1 = lines
    .map { it.toInt() }
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedByDescending { it.value }
    .take(3)
    .map { it.key }
    .reduce{acc, curVal -> curVal * acc}

var res2 = lines
    .map { it.toInt() }
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedBy{ it.value }
    .take(3)
    .map { it.key }
    .reduce{acc, curVal -> curVal * acc}

println(res1)
println(res2)
