/*
* Day02 of Advent of code 2026
* by @mdyousufniaz
*/

fun main() {
    // A lambda function to get a map of precedence of waypoints ( characters ) in a String called `program`
    val getWayPointMap: (String) -> Map<Char, Byte> = {
        program -> program
            .mapIndexed { index, item -> item to index.toByte() } // Using Byte, cause index <= 26
            .toMap()
    }

    // The map of the original precedence in way points
    val baseWayPointMap: Map<Char, Byte> = getWayPointMap("roygbv") 
    val inputProgram = readInput("Day02")[0]

    for (
        (index, program) in listOf(
            inputProgram, // For part1
            inputProgram.toCharArray() // for part2, reorganizing according to highest distance, starting from 'r'
            .sortedWith(
                compareBy { getWayPointMap("rvbgyo").getValue(it) }
            ).joinToString("")
        ).withIndex()
    ) {
        var distance: UInt = 0u
        var lastWayPointVal: Byte = baseWayPointMap.getValue('r') // first way point was 'r'

        for (wayPoint in program) {
            val currWayPointVal: Byte = baseWayPointMap.getValue(wayPoint)
            distance += (
                if (currWayPointVal == lastWayPointVal) 6u // if they are same, that means we have to move 
                                                           // a complete 6 unit
                else ((currWayPointVal - lastWayPointVal).mod(6)).toUByte() // else just add the modular offset
            )
            lastWayPointVal = currWayPointVal
        }
        "part${index + 1}: $distance".println() // for printing each parts distance
    }
}