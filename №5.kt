fun main() {
    val text = "the quick brown fox jumps over the lazy dog"
    val wordCounts = text.split(" ").groupingBy { it }.eachCount()

    wordCounts.entries
        .sortedByDescending { it.value } // Сортировка по убыванию количества
        .forEach { (word, count) ->
            println("$word  $count")
        }
}
