fun getMinInstructionCost(barcode: String): Int {
    val modifiedBarCode: String = barcode.trimEnd('?')
    val minSequenceLength: Int = maxOf(
        1,
        (modifiedBarCode.toSet() - '?').size
    )

    if (
        modifiedBarCode.length <= 2
        || minSequenceLength == modifiedBarCode.length
    ) return minSequenceLength

    for (
        sequenceLength in
        minSequenceLength..modifiedBarCode.length - 1
    ) {
        var hasFoundMinSeqLength: Boolean = true
        val colorBucket = CharArray(sequenceLength) { '?' }
        for ((index, color) in modifiedBarCode.withIndex()) {
            if (color == '?') continue

            val colorBucketIndex = index % sequenceLength
            when (colorBucket[colorBucketIndex]) {
                '?' -> colorBucket[colorBucketIndex] = color
                color -> {}
                else -> {
                    hasFoundMinSeqLength = false
                    break
                }
            } 
        }
        if (hasFoundMinSeqLength) return sequenceLength
    }

    return modifiedBarCode.length
}

fun main() {
    "part1: ${
        readInput("Day04").sumOf(::getMinInstructionCost)
    }".println()
    "part2: ${
        getMinInstructionCost(
            readInput("Day04").joinToString(separator="")
        )
    }".println()
}