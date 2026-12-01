package com.example.nihongomaster.model

enum class PracticeDeck(val title: String, val icon: String, val totalCount: Int) {
    HIRAGANA("Hiragana", "あ", 46),
    KATAKANA("Katakana", "ア", 46),
    KANJI("Kanji", "漢", 56),
    VOCAB("Palabras", "💬", 83)
}
enum class QuizCategory(val title: String, val icon: String) {
    HIRAGANA("Hiragana", "あ"),
    KATAKANA("Katakana", "ア"),
    KANJI("Kanji", "漢"),
    VOCAB("Palabras", "💬"),
    MIXED("Mixto", "🔀")
}
enum class QuizMode(val title: String) {
    MULTIPLE_CHOICE("Selección Múltiple"),
    WRITING("Escritura")
}
data class PracticeCard(
    val id: String,
    val deck: PracticeDeck,
    val frontText: String,              // Carácter o palabra japonesa
    val primaryAnswer: String,          // Respuesta principal en el Quiz
    val acceptedAnswers: List<String>,  // Respuestas válidas para el modo Escritura
    val backTitle: String,              // Título dorado al voltear la Flashcard
    val backSubtitle: String,           // Lecturas o significado al voltear
    val backExtra: String               // Ejemplo o categoría
)
data class QuizQuestion(
    val card: PracticeCard,
    val promptQuestion: String,
    val options: List<String>           // 4 opciones para Selección Múltiple
)