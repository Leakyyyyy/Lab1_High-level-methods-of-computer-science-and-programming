fun main() {
    val text = "the quick brown fox jumps over the lazy dog"
    val words = text.split(" ")
    val wor = words.sorted()

    for (word in wor) {
        println(word)
    }
}
