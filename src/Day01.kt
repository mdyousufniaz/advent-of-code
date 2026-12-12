/*
* Day01 of Advent of code 2026
* by @mdyousufniaz
*/

fun main() {
    // Ids needed for generating part 1 & 2 results
    val selectedIds: List<UShort> = readInput("Day01") // Reading the file as a List of String 
    .groupingBy{ it } // Grouping by ids ( String )
    .eachCount() // Occurance Count
    .entries // Taking each <key, val> pair ( key: String, val: Int)
    .sortedByDescending { it.value }  // As the name suggests
    .let { list -> list.take(3) + list.takeLast(3) } // Taking top & bottom 3 for part 1 & 2
    .map { it.key.toUShort() } // Coverting Int -> UShort ( id is atmost 3 digits, so UShort is perfect! )
    
    // Iterating 2 times to 2 parts
    for (i in 0..1) {
        val startIndex = i * 3
        "Part${i + 1}: ${
            selectedIds
            .subList(startIndex, startIndex + 3) // Taking each subList for each part
            .fold(1u) { mul, id -> id * mul } // Just multiplying the UShort Ids ( results are in UInt )
        }".println()
    }
}