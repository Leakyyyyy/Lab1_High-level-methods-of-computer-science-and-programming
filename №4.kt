fun main() {
    val text = "the quick brown fox jumps over the lazy dog"
    val words = text.split(" ")
    val wordCounts = words.groupingBy { it }.eachCount()
    val uniqueWords = words.distinct().sorted()

    for (word in uniqueWords) {
        println("$word  ${wordCounts[word]}")
    }
}
