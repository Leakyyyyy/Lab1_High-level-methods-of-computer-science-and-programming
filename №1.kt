fun main() {
    val text = "the quick brown fox jumps over the lazy dog"
    val words = text.split(" ") // Простое разделение по пробелам

    for (word in words) {
        println(word)
    }
}
