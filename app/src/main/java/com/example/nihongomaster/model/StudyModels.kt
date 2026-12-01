package com.example.nihongomaster.model


enum class KanjiCategory(val label: String) {
    NUMEROS("Números"),
    NATURALEZA("Naturaleza"),
    PERSONAS("Personas"),
    ACCIONES("Acciones"),
    TIEMPO("Tiempo"),
    OTROS("Otros")
}

enum class VocabCategory(val label: String) {
    SALUDOS("Saludos"),
    FAMILIA("Familia"),
    COMIDA("Comida"),
    COLORES("Colores"),
    ANIMALES("Animales"),
    CUERPO("Cuerpo"),
    LUGARES("Lugares"),
    OBJETOS("Objetos"),
    ADJETIVOS("Adjetivos"),
    FRASES("Frases")
}

data class KanjiItem(
    val id: String,              // Ej: "kanji_一"
    val character: String,       // Ej: "一"
    val meaning: String,         // Ej: "Uno"
    val onyomi: String,          // Ej: "イチ, イツ"
    val kunyomi: String,         // Ej: "ひと(つ)"
    val example: String,         // Ej: "一つ (hitotsu) - Una cosa"
    val category: KanjiCategory
)

data class VocabItem(
    val id: String,              // Ej: "vocab_1"
    val japanese: String,        // Ej: "こんにちは"
    val romaji: String,          // Ej: "Konnichiwa"
    val meaning: String,         // Ej: "Hola / Buenas tardes"
    val example: String,         // Ej: "こんにちは、元気ですか。"
    val category: VocabCategory
)
