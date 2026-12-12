import kotlin.math.pow

internal interface Button {
    fun press(number: UInt): UInt
}

internal class AppendButton internal constructor(
    internal val A: UInt
): Button {
    override fun press(number: UInt): UInt = number * 10u + A
}

internal class MultiplyButton internal constructor(
    internal val A: UInt
): Button {
    override fun press(number: UInt): UInt = number * A
}

internal class DivideButton internal constructor(
    internal val A: UInt
): Button {
    override fun press(number: UInt): UInt = number / A
}

internal class ReplaceButton internal constructor(
    internal val A: UInt,
    internal val B: UInt
): Button {
    override fun press(number: UInt): UInt = number
        .toString()
        .replace(A.toString(), B.toString())
        .toUInt()
}

internal object OctButton: Button {
    override fun press(number: UInt): UInt = number
        .toString(8)
        .toUInt()
}

internal object BackspaceButton: Button {
    override fun press(number: UInt): UInt = number / 10u
}

internal fun buttonFactory(buttonRepr: String): Button {
    val buttonRepr = buttonRepr.removeSurrounding("[", "]")
    return when (buttonRepr[0]) {
        '*' -> MultiplyButton(buttonRepr.substring(1).toUInt())
        '/' -> DivideButton(buttonRepr.substring(1).toUInt())
        'o' -> OctButton
        'b' -> BackspaceButton
        else -> {
            if (buttonRepr.contains("->")) {
                val numbers: List<UInt> = buttonRepr.split("->").map { it.toUInt() }
                ReplaceButton(numbers[0], numbers[1])
            } else {
                AppendButton(buttonRepr.toUInt())
            }
        }
    }
}

fun main() {
    val buttons: List<Button> = readInput("Day05")[0]
        .split(" ")
        .map(::buttonFactory)
    
    val uniqueNumbers: MutableSet<UInt> = mutableSetOf(0u)

    var inputUniqueNumbers: Set<UInt> = uniqueNumbers.toSet()
    
    do {
        val outputUniqueNumbers: Set<UInt> = buttons
        .flatMap {
            button -> inputUniqueNumbers
                .map { it -> button.press(it) }
                .filter { it -> it <= 9999u }
        }.toSet()

        inputUniqueNumbers = outputUniqueNumbers - uniqueNumbers
        uniqueNumbers += inputUniqueNumbers

    } while (!inputUniqueNumbers.isEmpty())

    "${uniqueNumbers.sum()}".println()
}

