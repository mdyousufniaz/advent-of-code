fun main() {
    // 2D List containing the map of the garden
    val map: List<String> = readInput("Day03")
    val maxRowIndex: Int = map.size - 1 
    val maxColIndex: Int = map[0].length - 1

    var gridAlignedSquareCount: UShort = 0u
    var rotatedSquareCount: UShort = 0u

    for (point0X in 0..<maxRowIndex) {
        for (point0Y in 0..<maxColIndex) {
            
            if (map[point0X][point0Y] == '.') continue

            for (
                point1Offset in 1..minOf(
                    maxRowIndex - point0X,
                    maxColIndex - point0Y
                )
            ) {
                val point1Y = point0Y + point1Offset
                if (map[point0X][point1Y] == '.') continue

                val point2X = point0X + point1Offset
                if (
                    map[point2X][point0Y] == '.'
                    || map[point2X][point1Y] == '.'
                ) continue

                gridAlignedSquareCount++
            }

            if (point0X == maxRowIndex - 1) continue
            if (point0Y == 0) continue

            for (point1XOffset in 1..point0Y) {
                for (
                    point1YOffset in 1..maxColIndex - point0Y
                ) {
                    if (point1XOffset + point1YOffset > maxRowIndex - point0X) break

                    val point1X = point0X + point1XOffset
                    val point1Y = point0Y + point1YOffset

                    if (map[point1X][point1Y] == '.') continue
                    if (
                        map[point0X + point1YOffset][point0Y - point1XOffset] == '.'
                        || map[point1X + point1YOffset][point1Y - point1XOffset] == '.'
                    ) continue
                    rotatedSquareCount++
                }
            }
        }
    }
    "gridAlignedSquareCount = $gridAlignedSquareCount".println()
    "rotatedSquareCount = $rotatedSquareCount".println()
    "totalSquareCount = ${gridAlignedSquareCount + rotatedSquareCount}".println()
}