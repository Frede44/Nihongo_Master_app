package com.example.nihongomaster.model

enum class KanaType(val title: String, val glyph: String) {
    HIRAGANA("Hiragana", "あ"),
    KATAKANA("Katakana", "ア")
}
enum class KanaGroup(val label: String, val columns: Int) {
    BASICOS("Básicos (46)", 5),
    DAKUTEN("Dakuten (25)", 5),
    COMBINACIONES("Combinaciones (33)", 3)
}

data class KanaItem(
    val id: String,          // Identificador único para guardar progreso (ej: "h_あ", "k_ア")
    val character: String,   // Carácter japonés
    val romaji: String,      // Lectura romaji
    val rowName: String,     // Fila consonante (Vocales, K, S, T...)
    val type: KanaType,
    val group: KanaGroup
)
data class KanaRow(
    val rowName: String,
    val items: List<KanaItem?> // null representa el espacio vacío "·" en las filas Y / W
)