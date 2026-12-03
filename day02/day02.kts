import java.io.File

val PROD = true
val testInput = "roygbvroygbvroygbv"

val line: String = if (PROD) File("input.txt").readText() else testInput

val prefix = "r"
val newLine = prefix.asSequence() + line.asSequence()

val roadmap: Map<Char, Int> = mapOf(
    'r' to 6,
    'o' to 1,
    'y' to 2,
    'g' to 3,
    'b' to 4,
    'v' to 5,
)

var res1 = newLine
    .map { roadmap.getOrDefault(it, -1) }
    .windowed(2)
    .sumOf { (prev, cur) -> if (cur > prev) cur - prev else cur + 6 - prev }

var res2 = newLine
    .map { roadmap.getOrDefault(it, -1) }
    .sortedByDescending { it }
    .windowed(2)
    .sumOf { (prev, cur) -> if (cur > prev) cur - prev else cur + 6 - prev }

println(res1)
println(res2)
