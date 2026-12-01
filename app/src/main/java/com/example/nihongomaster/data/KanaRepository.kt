package com.example.nihongomaster.data

import com.example.nihongomaster.model.KanaGroup
import com.example.nihongomaster.model.KanaItem
import com.example.nihongomaster.model.KanaRow
import com.example.nihongomaster.model.KanaType

object KanaRepository {
    fun getRows(type: KanaType, group: KanaGroup): List<KanaRow> {
        val rawRows = when (type) {
            KanaType.HIRAGANA -> when (group) {
                KanaGroup.BASICOS -> hiraganaBasicos
                KanaGroup.DAKUTEN -> hiraganaDakuten
                KanaGroup.COMBINACIONES -> hiraganaCombinaciones
            }
            KanaType.KATAKANA -> when (group) {
                KanaGroup.BASICOS -> katakanaBasicos
                KanaGroup.DAKUTEN -> katakanaDakuten
                KanaGroup.COMBINACIONES -> katakanaCombinaciones
            }
        }
        val prefix = if (type == KanaType.HIRAGANA) "h_" else "k_"
        return rawRows.map { (rowName, pairs) ->
            KanaRow(
                rowName = rowName,
                items = pairs.map { pair ->
                    pair?.let { (char, romaji) ->
                        KanaItem(
                            id = "$prefix$char",
                            character = char,
                            romaji = romaji,
                            rowName = rowName,
                            type = type,
                            group = group
                        )
                    }
                }
            )
        }
    }
    // -----------------------------------------------------------------------
    // HIRAGANA (46 Básicos, 25 Dakuten, 33 Combinaciones)
    // -----------------------------------------------------------------------
    private val hiraganaBasicos = listOf(
        "Vocales" to listOf("あ" to "a", "い" to "i", "う" to "u", "え" to "e", "お" to "o"),
        "K" to listOf("か" to "ka", "き" to "ki", "く" to "ku", "け" to "ke", "こ" to "ko"),
        "S" to listOf("さ" to "sa", "し" to "shi", "す" to "su", "せ" to "se", "そ" to "so"),
        "T" to listOf("た" to "ta", "ち" to "chi", "つ" to "tsu", "て" to "te", "と" to "to"),
        "N" to listOf("な" to "na", "に" to "ni", "ぬ" to "nu", "ね" to "ne", "の" to "no"),
        "H" to listOf("は" to "ha", "ひ" to "hi", "ふ" to "fu", "へ" to "he", "ほ" to "ho"),
        "M" to listOf("ま" to "ma", "み" to "mi", "む" to "mu", "め" to "me", "も" to "mo"),
        "Y" to listOf("や" to "ya", null, "ゆ" to "yu", null, "よ" to "yo"),
        "R" to listOf("ら" to "ra", "り" to "ri", "る" to "ru", "れ" to "re", "ろ" to "ro"),
        "W" to listOf("わ" to "wa", null, null, null, "を" to "wo"),
        "Especial" to listOf("ん" to "n")
    )
    private val hiraganaDakuten = listOf(
        "G" to listOf("が" to "ga", "ぎ" to "gi", "ぐ" to "gu", "げ" to "ge", "ご" to "go"),
        "Z" to listOf("ざ" to "za", "じ" to "ji", "ず" to "zu", "ぜ" to "ze", "ぞ" to "zo"),
        "D" to listOf("だ" to "da", "ぢ" to "ji", "づ" to "zu", "で" to "de", "ど" to "do"),
        "B" to listOf("ば" to "ba", "び" to "bi", "ぶ" to "bu", "べ" to "be", "ぼ" to "bo"),
        "P" to listOf("ぱ" to "pa", "ぴ" to "pi", "ぷ" to "pu", "ぺ" to "pe", "ぽ" to "po")
    )
    private val hiraganaCombinaciones = listOf(
        "KY" to listOf("きゃ" to "kya", "きゅ" to "kyu", "きょ" to "kyo"),
        "SH" to listOf("しゃ" to "sha", "しゅ" to "shu", "しょ" to "sho"),
        "CH" to listOf("ちゃ" to "cha", "ちゅ" to "chu", "ちょ" to "cho"),
        "NY" to listOf("にゃ" to "nya", "にゅ" to "nyu", "にょ" to "nyo"),
        "HY" to listOf("ひゃ" to "hya", "ひゅ" to "hyu", "ひょ" to "hyo"),
        "MY" to listOf("みゃ" to "mya", "みゅ" to "myu", "みょ" to "myo"),
        "RY" to listOf("りゃ" to "rya", "りゅ" to "ryu", "りょ" to "ryo"),
        "GY" to listOf("ぎゃ" to "gya", "ぎゅ" to "gyu", "ぎょ" to "gyo"),
        "J" to listOf("じゃ" to "ja", "じゅ" to "ju", "じょ" to "jo"),
        "BY" to listOf("びゃ" to "bya", "びゅ" to "byu", "びょ" to "byo"),
        "PY" to listOf("ぴゃ" to "pya", "ぴゅ" to "pyu", "ぴょ" to "pyo")
    )
    // -----------------------------------------------------------------------
    // KATAKANA (46 Básicos, 25 Dakuten, 33 Combinaciones)
    // -----------------------------------------------------------------------
    private val katakanaBasicos = listOf(
        "Vocales" to listOf("ア" to "a", "イ" to "i", "ウ" to "u", "エ" to "e", "オ" to "o"),
        "K" to listOf("カ" to "ka", "キ" to "ki", "ク" to "ku", "ケ" to "ke", "コ" to "ko"),
        "S" to listOf("サ" to "sa", "シ" to "shi", "ス" to "su", "セ" to "se", "ソ" to "so"),
        "T" to listOf("タ" to "ta", "チ" to "chi", "ツ" to "tsu", "テ" to "te", "ト" to "to"),
        "N" to listOf("ナ" to "na", "ニ" to "ni", "ヌ" to "nu", "ネ" to "ne", "ノ" to "no"),
        "H" to listOf("ハ" to "ha", "ヒ" to "hi", "フ" to "fu", "ヘ" to "he", "ホ" to "ho"),
        "M" to listOf("マ" to "ma", "ミ" to "mi", "ム" to "mu", "メ" to "me", "モ" to "mo"),
        "Y" to listOf("ヤ" to "ya", null, "ユ" to "yu", null, "ヨ" to "yo"),
        "R" to listOf("ラ" to "ra", "リ" to "ri", "ル" to "ru", "レ" to "re", "ロ" to "ro"),
        "W" to listOf("ワ" to "wa", null, null, null, "ヲ" to "wo"),
        "Especial" to listOf("ン" to "n")
    )
    private val katakanaDakuten = listOf(
        "G" to listOf("ガ" to "ga", "ギ" to "gi", "グ" to "gu", "ゲ" to "ge", "ゴ" to "go"),
        "Z" to listOf("ザ" to "za", "ジ" to "ji", "ズ" to "zu", "ゼ" to "ze", "ゾ" to "zo"),
        "D" to listOf("ダ" to "da", "ヂ" to "ji", "ヅ" to "zu", "デ" to "de", "ド" to "do"),
        "B" to listOf("バ" to "ba", "ビ" to "bi", "ブ" to "bu", "ベ" to "be", "ボ" to "bo"),
        "P" to listOf("パ" to "pa", "ピ" to "pi", "プ" to "pu", "ペ" to "pe", "ポ" to "po")
    )
    private val katakanaCombinaciones = listOf(
        "KY" to listOf("キャ" to "kya", "キュ" to "kyu", "キョ" to "kyo"),
        "SH" to listOf("シャ" to "sha", "シュ" to "shu", "ショ" to "sho"),
        "CH" to listOf("チャ" to "cha", "チュ" to "chu", "チョ" to "cho"),
        "NY" to listOf("ニャ" to "nya", "ニュ" to "nyu", "ニョ" to "nyo"),
        "HY" to listOf("ヒャ" to "hya", "ヒュ" to "hyu", "ヒョ" to "hyo"),
        "MY" to listOf("ミャ" to "mya", "ミュ" to "myu", "ミョ" to "myo"),
        "RY" to listOf("リャ" to "rya", "リュ" to "ryu", "リョ" to "ryo"),
        "GY" to listOf("ギャ" to "gya", "ギュ" to "gyu", "ギョ" to "gyo"),
        "J" to listOf("ジャ" to "ja", "ジュ" to "ju", "ジョ" to "jo"),
        "BY" to listOf("ビャ" to "bya", "ビュ" to "byu", "ビョ" to "byo"),
        "PY" to listOf("ピャ" to "pya", "ピュ" to "pyu", "ピョ" to "pyo")
    )
}