package com.example.nihongomaster.data

import com.example.nihongomaster.model.*
import java.text.Normalizer
object PracticeRepository {
    val hiraganaCards: List<PracticeCard> by lazy {
        KanaRepository.getRows(KanaType.HIRAGANA, KanaGroup.BASICOS)
            .flatMap { it.items }
            .filterNotNull()
            .map { kana ->
                PracticeCard(
                    id = kana.id,
                    deck = PracticeDeck.HIRAGANA,
                    frontText = kana.character,
                    primaryAnswer = kana.romaji,
                    acceptedAnswers = listOf(kana.romaji),
                    backTitle = kana.romaji,
                    backSubtitle = "Hiragana • Fila ${kana.rowName}",
                    backExtra = "Romanización: ${kana.romaji}"
                )
            }
    }
    val katakanaCards: List<PracticeCard> by lazy {
        KanaRepository.getRows(KanaType.KATAKANA, KanaGroup.BASICOS)
            .flatMap { it.items }
            .filterNotNull()
            .map { kana ->
                PracticeCard(
                    id = kana.id,
                    deck = PracticeDeck.KATAKANA,
                    frontText = kana.character,
                    primaryAnswer = kana.romaji,
                    acceptedAnswers = listOf(kana.romaji),
                    backTitle = kana.romaji,
                    backSubtitle = "Katakana • Fila ${kana.rowName}",
                    backExtra = "Romanización: ${kana.romaji}"
                )
            }
    }
    val kanjiCards: List<PracticeCard> by lazy {
        StudyRepository.allKanji.map { kanji ->
            // Permite responder cualquiera de las palabras del significado (ej: "Sol" o "Día" en "Sol / Día")
            val splitMeanings = kanji.meaning.split("/").map { it.trim() }
            PracticeCard(
                id = kanji.id,
                deck = PracticeDeck.KANJI,
                frontText = kanji.character,
                primaryAnswer = kanji.meaning,
                acceptedAnswers = listOf(kanji.meaning) + splitMeanings,
                backTitle = kanji.meaning,
                backSubtitle = "On: ${kanji.onyomi} | Kun: ${kanji.kunyomi}",
                backExtra = kanji.example
            )
        }
    }
    val vocabCards: List<PracticeCard> by lazy {
        StudyRepository.allVocab.map { vocab ->
            val splitMeanings = vocab.meaning.split("/").map { it.trim() }
            PracticeCard(
                id = vocab.id,
                deck = PracticeDeck.VOCAB,
                frontText = vocab.japanese,
                primaryAnswer = vocab.meaning,
                // En modo escritura acepta tanto el significado en español como el romaji
                acceptedAnswers = listOf(vocab.meaning, vocab.romaji) + splitMeanings,
                backTitle = vocab.romaji,
                backSubtitle = vocab.meaning,
                backExtra = vocab.example
            )
        }
    }
    val allCards: List<PracticeCard> by lazy {
        hiraganaCards + katakanaCards + kanjiCards + vocabCards
    }
    fun getDeckCards(deck: PracticeDeck): List<PracticeCard> = when (deck) {
        PracticeDeck.HIRAGANA -> hiraganaCards
        PracticeDeck.KATAKANA -> katakanaCards
        PracticeDeck.KANJI -> kanjiCards
        PracticeDeck.VOCAB -> vocabCards
    }
    fun generateQuizQuestions(category: QuizCategory, count: Int): List<QuizQuestion> {
        val pool = when (category) {
            QuizCategory.HIRAGANA -> hiraganaCards
            QuizCategory.KATAKANA -> katakanaCards
            QuizCategory.KANJI -> kanjiCards
            QuizCategory.VOCAB -> vocabCards
            QuizCategory.MIXED -> allCards
        }
        val selectedCards = pool.shuffled().take(count.coerceAtMost(pool.size))
        return selectedCards.map { card ->
            val sameDeckPool = getDeckCards(card.deck)
            val distractors = sameDeckPool
                .filter { it.id != card.id && it.primaryAnswer != card.primaryAnswer }
                .shuffled()
                .take(3)
                .map { it.primaryAnswer }
            val options = (distractors + card.primaryAnswer).shuffled()
            val prompt = when (card.deck) {
                PracticeDeck.HIRAGANA, PracticeDeck.KATAKANA -> "¿Cuál es la lectura de este carácter?"
                PracticeDeck.KANJI -> "¿Cuál es el significado de este Kanji?"
                PracticeDeck.VOCAB -> "¿Qué significa esta palabra?"
            }
            QuizQuestion(
                card = card,
                promptQuestion = prompt,
                options = options
            )
        }
    }
    // Normaliza acentos y mayúsculas para evaluar el modo Escritura de forma justa
    fun isWritingAnswerCorrect(userInput: String, card: PracticeCard): Boolean {
        val cleanInput = normalizeText(userInput)
        if (cleanInput.isEmpty()) return false
        return card.acceptedAnswers.any { normalizeText(it) == cleanInput }
    }
    private fun normalizeText(input: String): String {
        val normalized = Normalizer.normalize(input.trim().lowercase(), Normalizer.Form.NFD)
        return normalized.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
    }
}