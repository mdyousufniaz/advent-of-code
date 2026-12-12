import kotlin.math.sqrt

fun main() {
    val adjacencyList = mutableMapOf<UShort, MutableList<UShort>>()
    fun addEdge(lightId1: UShort, lightId2: UShort) {
        adjacencyList.getOrPut(lightId1) { mutableListOf<UShort>() }.add(lightId2)
        adjacencyList.getOrPut(lightId2) { mutableListOf<UShort>() }.add(lightId1)
    }

    fun getPartialAxes(
        targetLightId: UShort,
        baseLightId: UShort,
        terminationNeighbourCount: UByte
    ): List<Ushort> {
        var partialAxis = mutableListOf<Ushort>(targetLightId)
        var lastLightId: UShort = baseLightId
        val neighbours: List<UShort> = adjacencyList[targetLightId]
        
        while (neighbours.size != terminationNeighbourCount) {
            val newTargetLightId = (
                neighbours - lastLightId
            ).first(::doNotShareSameNeighbour)

            partialAxis.append(newTargetLightId)
            lastLightId = targetLightId
            targetLightId = newTargetLightId
            neighbours = adjacencyList[targetLightId]
        }
        return partialAxis
    }

    fun doNotShareSameNeighbour(lightId1: UShort, lightId2: UShort): Boolean {
        return !adjacencyList[lightId1].any {
            it in adjacencyList[lightId2]
        }
    }

    fun getAxes(lightId: UShort): List<List<UShort>> {
        val neighbours: List<UShort> = adjacencyList[lightId]

        return when (neighbours.size) {
            4u -> {
                val neighbour0: UShort = neighbours[0]
                val neighbour1: UShort = neighbours
                    .subList(1, 4)
                    .first(::doNotShareSameNeighbour)
                val firstPair: List<UShort> = listOf(neighbour0, neighbour1)
                listOf(
                    firstPair,
                    neighbours - firstPair
                ).map {
                    it -> (
                        getPartialAxes(it[0], lightId, 3u).reversed()
                        + lightId
                        + getPartialAxes(it[1], lightId, 3u)
                    )
                }
            }

            3u -> {
                val aloneNeighbour: Ushort = neighbours.
                first { it -> adjacencyList[it].size == 4 }

                val pair: List<UShort> = neighbours - aloneNeighbour
                listOf(
                    getPartialAxes(aloneNeighbour, lightId, 3u),
                    (
                        getPartialAxes(pair[0], lightId, 2u).reversed()
                        + lightId
                        + getPartialAxes(pair[1], lightId, 2u)
                    )
                )
            }

            2u -> {
                neighbours.map {
                    it -> getPartialAxes(it, lightId, 2u)
                }
            }
        }
    }

    for (line in readInput("Day06")) {
        val match: MatchResult? = Regex("""(\d+)-(\d+(?:,\d+)*)""").find(line)

        match?.let {
            val srcLightID: UShort = match.groupValues[1].toUShort()
            val destLightIDs: List<UShort> = match.groupValues[2]
                .split(",")
                .map(String::toUShort)

            for (destLightID in destLightIDs) {
                addEdge(srcLightID, destLightID)
            }
        }
    }

    var targetLightId: UShort = adjacencyList
        .entries
        .filter { it.value.size == 2 }
        .map { it.key }.random()

    var neighbours: List<UShort> = adjacencyList.getValue(targetLightId)
    val timeToWalk = sqrt(adjacencyList.size.toFloat()).toInt() / 2 

    repeat (timeToWalk) {
        targetLightId = (
            (
                adjacencyList.getValue(neighbours[0])
                intersect adjacencyList.getValue(neighbours[1])
            ) - targetLightId
        ).first()

        neighbours = (
            adjacencyList.getValue(targetLightId).toSet()
            - neighbours.toSet()
        ).toList()
    }

    "targetLightId = $targetLightId".println()
    
}