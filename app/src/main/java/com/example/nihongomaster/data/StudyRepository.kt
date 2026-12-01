package com.example.nihongomaster.data

import com.example.nihongomaster.model.*

object StudyRepository {
    fun getKanjiByCategory(category: KanjiCategory): List<KanjiItem> =
        allKanji.filter { it.category == category }
    fun getVocabByCategory(category: VocabCategory): List<VocabItem> =
        allVocab.filter { it.category == category }
    private fun k(
        char: String,
        meaning: String,
        on: String,
        kun: String,
        ex: String,
        cat: KanjiCategory
    ) = KanjiItem(
        id = "kanji_$char",
        character = char,
        meaning = meaning,
        onyomi = on,
        kunyomi = kun,
        example = ex,
        category = cat
    )
    // -----------------------------------------------------------------------
    // 56 KANJI ESENCIALES JLPT N5 (6 Categorías)
    // -----------------------------------------------------------------------
    val allKanji: List<KanjiItem> = listOf(
        // NÚMEROS (12)
        k("一", "Uno", "イチ", "ひと(つ)", "一つ (hitotsu) — Uno", KanjiCategory.NUMEROS),
        k("二", "Dos", "ニ", "ふた(つ)", "二つ (futatsu) — Dos", KanjiCategory.NUMEROS),
        k("三", "Tres", "サン", "みっ(つ)", "三つ (mittsu) — Tres", KanjiCategory.NUMEROS),
        k("四", "Cuatro", "シ", "よん, よっ(つ)", "四月 (shigatsu) — Abril", KanjiCategory.NUMEROS),
        k("五", "Cinco", "ゴ", "いつ(つ)", "五つ (itsutsu) — Cinco", KanjiCategory.NUMEROS),
        k("六", "Seis", "ロク", "むっ(つ)", "六つ (muttsu) — Seis", KanjiCategory.NUMEROS),
        k("七", "Siete", "シチ", "なな(つ)", "七時 (shichiji) — Las siete", KanjiCategory.NUMEROS),
        k("八", "Ocho", "ハチ", "やっ(つ)", "八つ (yattsu) — Ocho", KanjiCategory.NUMEROS),
        k("九", "Nueve", "キュウ, ク", "ここの(つ)", "九つ (kokonotsu) — Nueve", KanjiCategory.NUMEROS),
        k("十", "Diez", "ジュウ", "とお", "十日 (tooka) — Día diez", KanjiCategory.NUMEROS),
        k("百", "Cien", "ヒャク", "もも", "三百 (sanbyaku) — Trescientos", KanjiCategory.NUMEROS),
        k("千", "Mil", "セン", "ち", "千円 (sen'en) — Mil yenes", KanjiCategory.NUMEROS),
        // NATURALEZA (10)
        k("日", "Sol / Día", "ニチ, ジツ", "ひ, -か", "日本 (Nihon) — Japón", KanjiCategory.NATURALEZA),
        k("月", "Luna / Mes", "ゲツ, ガツ", "つき", "月曜日 (getsuyoubi) — Lunes", KanjiCategory.NATURALEZA),
        k("火", "Fuego", "カ", "ひ", "火曜日 (kayoubi) — Martes", KanjiCategory.NATURALEZA),
        k("水", "Agua", "スイ", "みず", "水 (mizu) — Agua", KanjiCategory.NATURALEZA),
        k("木", "Árbol / Madera", "モク, ボク", "き", "木 (ki) — Árbol", KanjiCategory.NATURALEZA),
        k("金", "Oro / Dinero", "キン, コン", "かね", "お金 (okane) — Dinero", KanjiCategory.NATURALEZA),
        k("土", "Tierra / Suelo", "ド, ト", "つち", "土曜日 (doyoubi) — Sábado", KanjiCategory.NATURALEZA),
        k("山", "Montaña", "サン", "やま", "富士山 (Fujisan) — Monte Fuji", KanjiCategory.NATURALEZA),
        k("川", "Río", "セン", "かわ", "川 (kawa) — Río", KanjiCategory.NATURALEZA),
        k("雨", "Lluvia", "ウ", "あめ", "雨 (ame) — Lluvia", KanjiCategory.NATURALEZA),
        // PERSONAS (8)
        k("人", "Persona", "ジン, ニン", "ひと", "日本人 (nihonjin) — Japonés", KanjiCategory.PERSONAS),
        k("子", "Niño / Hijo", "シ, ス", "こ", "子ども (kodomo) — Niño", KanjiCategory.PERSONAS),
        k("女", "Mujer", "ジョ, ニョ", "おんな", "女の人 (onna no hito) — Mujer", KanjiCategory.PERSONAS),
        k("男", "Hombre", "ダン, ナン", "おとこ", "男の人 (otoko no hito) — Hombre", KanjiCategory.PERSONAS),
        k("友", "Amigo", "ユウ", "とも", "友達 (tomodachi) — Amigo", KanjiCategory.PERSONAS),
        k("父", "Padre", "フ", "ちち", "お父さん (otousan) — Padre", KanjiCategory.PERSONAS),
        k("母", "Madre", "ボ", "はは", "お母さん (okaasan) — Madre", KanjiCategory.PERSONAS),
        k("名", "Nombre", "メイ, ミョウ", "な", "名前 (namae) — Nombre", KanjiCategory.PERSONAS),
        // ACCIONES (9)
        k("見", "Ver / Mirar", "ケン", "み(る)", "見る (miru) — Ver", KanjiCategory.ACCIONES),
        k("行", "Ir", "コウ, ギョウ", "い(く)", "行く (iku) — Ir", KanjiCategory.ACCIONES),
        k("来", "Venir", "ライ", "く(る)", "来る (kuru) — Venir", KanjiCategory.ACCIONES),
        k("食", "Comer", "ショク", "た(べる)", "食べる (taberu) — Comer", KanjiCategory.ACCIONES),
        k("飲", "Beber", "イン", "の(む)", "飲む (nomu) — Beber", KanjiCategory.ACCIONES),
        k("読", "Leer", "ドク", "よ(む)", "読む (yomu) — Leer", KanjiCategory.ACCIONES),
        k("書", "Escribir", "ショ", "か(く)", "書く (kaku) — Escribir", KanjiCategory.ACCIONES),
        k("話", "Hablar", "ワ", "はな(す)", "話す (hanasu) — Hablar", KanjiCategory.ACCIONES),
        k("聞", "Escuchar", "ブン, モン", "き(く)", "聞く (kiku) — Escuchar / Preguntar", KanjiCategory.ACCIONES),
        // TIEMPO (8)
        k("年", "Año", "ネン", "とし", "今年 (kotoshi) — Este año", KanjiCategory.TIEMPO),
        k("時", "Tiempo / Hora", "ジ", "とき", "時間 (jikan) — Tiempo", KanjiCategory.TIEMPO),
        k("分", "Minuto / Entender", "フン, ブン", "わ(かる)", "五分 (gofun) — Cinco minutos", KanjiCategory.TIEMPO),
        k("今", "Ahora", "コン, キン", "いま", "今日 (kyou) — Hoy", KanjiCategory.TIEMPO),
        k("先", "Anterior / Primero", "セン", "さき", "先生 (sensei) — Maestro", KanjiCategory.TIEMPO),
        k("生", "Vida / Nacer", "セイ, ショウ", "い(きる), う(まれる)", "学生 (gakusei) — Estudiante", KanjiCategory.TIEMPO),
        k("前", "Antes / Delante", "ゼン", "まえ", "午前 (gozen) — A.M. / Mañana", KanjiCategory.TIEMPO),
        k("後", "Después / Detrás", "ゴ, コウ", "あと, うし(ろ)", "午後 (gogo) — P.M. / Tarde", KanjiCategory.TIEMPO),
        // OTROS (9)
        k("大", "Grande", "ダイ, タイ", "おお(きい)", "大きい (ookii) — Grande", KanjiCategory.OTROS),
        k("小", "Pequeño", "ショウ", "ちい(さい)", "小さい (chiisai) — Pequeño", KanjiCategory.OTROS),
        k("中", "Centro / Dentro", "チュウ", "なか", "中 (naka) — Dentro", KanjiCategory.OTROS),
        k("上", "Arriba", "ジョウ", "うえ, あ(がる)", "上 (ue) — Arriba", KanjiCategory.OTROS),
        k("下", "Abajo", "カ, ゲ", "した, さ(がる)", "下 (shita) — Abajo", KanjiCategory.OTROS),
        k("本", "Libro / Origen", "ホン", "もと", "本 (hon) — Libro", KanjiCategory.OTROS),
        k("学", "Estudio / Aprender", "ガク", "まな(ぶ)", "大学 (daigaku) — Universidad", KanjiCategory.OTROS),
        k("校", "Escuela", "コウ", "—", "学校 (gakkou) — Escuela", KanjiCategory.OTROS),
        k("国", "País", "コク", "くに", "外国 (gaikoku) — País extranjero", KanjiCategory.OTROS)
    )
    // -----------------------------------------------------------------------
    // 83 PALABRAS BÁSICAS (10 Categorías)
    // -----------------------------------------------------------------------
    private val rawVocab = listOf(
        // SALUDOS (9)
        Triple("こんにちは", "Konnichiwa", "Hola / Buenas tardes") to ("こんにちは、元気ですか。" to VocabCategory.SALUDOS),
        Triple("おはようございます", "Ohayou gozaimasu", "Buenos días") to ("先生、おはようございます。" to VocabCategory.SALUDOS),
        Triple("こんばんは", "Konbanwa", "Buenas noches (al llegar)") to ("こんばんは、いい夜ですね。" to VocabCategory.SALUDOS),
        Triple("おやすみなさい", "Oyasuminasai", "Buenas noches (al dormir)") to ("また明日、おやすみなさい。" to VocabCategory.SALUDOS),
        Triple("ありがとう", "Arigatou", "Gracias") to ("手伝ってくれてありがとう。" to VocabCategory.SALUDOS),
        Triple("すみません", "Sumimasen", "Disculpe / Lo siento") to ("すみません、駅はどこですか。" to VocabCategory.SALUDOS),
        Triple("はい", "Hai", "Sí") to ("はい、わかりました。" to VocabCategory.SALUDOS),
        Triple("いいえ", "Iie", "No / De nada") to ("いいえ、大丈夫です。" to VocabCategory.SALUDOS),
        Triple("さようなら", "Sayounara", "Adiós") to ("先生、さようなら。" to VocabCategory.SALUDOS),
        // FAMILIA (8)
        Triple("家族", "Kazoku", "Familia") to ("私の家族は四人です。" to VocabCategory.FAMILIA),
        Triple("お父さん", "Otousan", "Padre") to ("お父さんは会社員です。" to VocabCategory.FAMILIA),
        Triple("お母さん", "Okaasan", "Madre") to ("お母さんの料理はおいしい。" to VocabCategory.FAMILIA),
        Triple("お兄さん", "Oniisan", "Hermano mayor") to ("お兄さんは大学生です。" to VocabCategory.FAMILIA),
        Triple("お姉さん", "Oneesan", "Hermana mayor") to ("お姉さんは東京にいます。" to VocabCategory.FAMILIA),
        Triple("弟", "Otouto", "Hermano menor") to ("弟はサッカーが好きです。" to VocabCategory.FAMILIA),
        Triple("妹", "Imouto", "Hermana menor") to ("妹は高校生です。" to VocabCategory.FAMILIA),
        Triple("友達", "Tomodachi", "Amigo / Amiga") to ("友達と映画を見ます。" to VocabCategory.FAMILIA),
        // COMIDA (9)
        Triple("水", "Mizu", "Agua") to ("水をください。" to VocabCategory.COMIDA),
        Triple("お茶", "Ocha", "Té verde") to ("毎日お茶を飲みます。" to VocabCategory.COMIDA),
        Triple("ご飯", "Gohan", "Arroz / Comida") to ("朝ご飯を食べました。" to VocabCategory.COMIDA),
        Triple("パン", "Pan", "Pan") to ("朝はパンを食べます。" to VocabCategory.COMIDA),
        Triple("肉", "Niku", "Carne") to ("肉と野菜を買います。" to VocabCategory.COMIDA),
        Triple("魚", "Sakana", "Pescado") to ("日本の魚はおいしいです。" to VocabCategory.COMIDA),
        Triple("野菜", "Yasai", "Verduras") to ("野菜をたくさん食べます。" to VocabCategory.COMIDA),
        Triple("果物", "Kudamono", "Fruta") to ("果物が大好きです。" to VocabCategory.COMIDA),
        Triple("卵", "Tamago", "Huevo") to ("卵を二つ買いました。" to VocabCategory.COMIDA),
        // COLORES (8)
        Triple("赤", "Aka", "Rojo") to ("赤いりんごを買いました。" to VocabCategory.COLORES),
        Triple("青", "Ao", "Azul") to ("今日は空が青いです。" to VocabCategory.COLORES),
        Triple("白", "Shiro", "Blanco") to ("白い猫がいます。" to VocabCategory.COLORES),
        Triple("黒", "Kuro", "Negro") to ("黒い靴を履いています。" to VocabCategory.COLORES),
        Triple("黄色", "Kiiro", "Amarillo") to ("黄色い花が咲きました。" to VocabCategory.COLORES),
        Triple("緑", "Midori", "Verde") to ("公園は緑が多いです。" to VocabCategory.COLORES),
        Triple("紫", "Murasaki", "Morado") to ("紫の服が好きです。" to VocabCategory.COLORES),
        Triple("ピンク", "Pinku", "Rosa") to ("桜はピンクの花です。" to VocabCategory.COLORES),
        // ANIMALES (8)
        Triple("犬", "Inu", "Perro") to ("公園で犬と散歩します。" to VocabCategory.ANIMALES),
        Triple("猫", "Neko", "Gato") to ("猫がソファで寝ています。" to VocabCategory.ANIMALES),
        Triple("鳥", "Tori", "Pájaro") to ("木の上に鳥がいます。" to VocabCategory.ANIMALES),
        Triple("馬", "Uma", "Caballo") to ("馬はとても速いです。" to VocabCategory.ANIMALES),
        Triple("牛", "Ushi", "Vaca") to ("牧場に牛がいます。" to VocabCategory.ANIMALES),
        Triple("豚", "Buta", "Cerdo") to ("豚の絵を描きました。" to VocabCategory.ANIMALES),
        Triple("兎", "Usagi", "Conejo") to ("白い兎がかわいいです。" to VocabCategory.ANIMALES),
        Triple("熊", "Kuma", "Oso") to ("森に熊が住んでいます。" to VocabCategory.ANIMALES),
        // CUERPO (8)
        Triple("頭", "Atama", "Cabeza") to ("頭がちょっと痛いです。" to VocabCategory.CUERPO),
        Triple("目", "Me", "Ojo") to ("目が大きいです。" to VocabCategory.CUERPO),
        Triple("耳", "Mimi", "Oreja / Oído") to ("うさぎは耳が長いです。" to VocabCategory.CUERPO),
        Triple("口", "Kuchi", "Boca") to ("口を開けてください。" to VocabCategory.CUERPO),
        Triple("手", "Te", "Mano") to ("手を洗ってください。" to VocabCategory.CUERPO),
        Triple("足", "Ashi", "Pie / Pierna") to ("たくさん歩いて足が疲れた。" to VocabCategory.CUERPO),
        Triple("顔", "Kao", "Cara / Rostro") to ("朝起きて顔を洗います。" to VocabCategory.CUERPO),
        Triple("心", "Kokoro", "Corazón / Mente") to ("心が温かい人です。" to VocabCategory.CUERPO),
        // LUGARES (8)
        Triple("日本", "Nihon", "Japón") to ("来年、日本へ行きたいです。" to VocabCategory.LUGARES),
        Triple("学校", "Gakkou", "Escuela") to ("毎日学校へ行きます。" to VocabCategory.LUGARES),
        Triple("駅", "Eki", "Estación de tren") to ("駅で友達と会います。" to VocabCategory.LUGARES),
        Triple("家", "Ie", "Casa") to ("家で日本語を勉強します。" to VocabCategory.LUGARES),
        Triple("店", "Mise", "Tienda") to ("この店はとても人気です。" to VocabCategory.LUGARES),
        Triple("病院", "Byouin", "Hospital") to ("病院へ薬をもらいに行く。" to VocabCategory.LUGARES),
        Triple("公園", "Kouen", "Parque") to ("公園で本を読みます。" to VocabCategory.LUGARES),
        Triple("図書館", "Toshokan", "Biblioteca") to ("図書館は静かです。" to VocabCategory.LUGARES),
        // OBJETOS (8)
        Triple("本", "Hon", "Libro") to ("日本語の本を読みます。" to VocabCategory.OBJETOS),
        Triple("車", "Kuruma", "Coche / Auto") to ("新しい車を買いました。" to VocabCategory.OBJETOS),
        Triple("電話", "Denwa", "Teléfono") to ("友達に電話をかけます。" to VocabCategory.OBJETOS),
        Triple("時計", "Tokei", "Reloj") to ("この時計は日本のものです。" to VocabCategory.OBJETOS),
        Triple("鞄", "Kaban", "Bolso / Mochila") to ("鞄の中にノートがあります。" to VocabCategory.OBJETOS),
        Triple("傘", "Kasa", "Paraguas") to ("雨なので傘を持っています。" to VocabCategory.OBJETOS),
        Triple("靴", "Kutsu", "Zapatos") to ("玄関で靴を脱ぎます。" to VocabCategory.OBJETOS),
        Triple("鍵", "Kagi", "Llave") to ("部屋の鍵を探しています。" to VocabCategory.OBJETOS),
        // ADJETIVOS (9)
        Triple("大きい", "Ookii", "Grande") to ("あそこに大きい山があります。" to VocabCategory.ADJETIVOS),
        Triple("小さい", "Chiisai", "Pequeño") to ("小さい犬が走っています。" to VocabCategory.ADJETIVOS),
        Triple("新しい", "Atarashii", "Nuevo") to ("新しいパソコンを買った。" to VocabCategory.ADJETIVOS),
        Triple("古い", "Furui", "Viejo / Antiguo") to ("京都には古いお寺が多い。" to VocabCategory.ADJETIVOS),
        Triple("良い", "Ii / Yoi", "Bueno") to ("今日はとてもいい天気です。" to VocabCategory.ADJETIVOS),
        Triple("高い", "Takai", "Alto / Caro") to ("富士山は高い山です。" to VocabCategory.ADJETIVOS),
        Triple("安い", "Yasui", "Barato") to ("この店は果物が安いです。" to VocabCategory.ADJETIVOS),
        Triple("美味しい", "Oishii", "Delicioso") to ("このラーメンは美味しいです。" to VocabCategory.ADJETIVOS),
        Triple("楽しい", "Tanoshii", "Divertido") to ("日本語の勉強は楽しいです。" to VocabCategory.ADJETIVOS),
        // FRASES (8)
        Triple("お元気ですか", "Ogenki desu ka", "¿Cómo estás?") to ("お久しぶりです、お元気ですか。" to VocabCategory.FRASES),
        Triple("元気です", "Genki desu", "Estoy bien") to ("はい、おかげさまで元気です。" to VocabCategory.FRASES),
        Triple("いただきます", "Itadakimasu", "Buen provecho (antes de comer)") to ("手を合わせて、いただきます。" to VocabCategory.FRASES),
        Triple("ごちそうさまでした", "Gochisousama deshita", "Gracias por la comida") to ("おいしかったです、ごちそうさまでした。" to VocabCategory.FRASES),
        Triple("よろしくお願いします", "Yoroshiku onegaishimasu", "Mucho gusto / Cuento contigo") to ("はじめまして、よろしくお願いします。" to VocabCategory.FRASES),
        Triple("わかりました", "Wakarimashita", "Entendido") to ("はい、よくわかりました。" to VocabCategory.FRASES),
        Triple("もう一度お願いします", "Mou ichido onegaishimasu", "Otra vez, por favor") to ("すみません、もう一度お願いします。" to VocabCategory.FRASES),
        Triple("頑張ってください", "Ganbatte kudasai", "¡Esfuérzate! / ¡Buena suerte!") to ("明日のテスト、頑張ってください。" to VocabCategory.FRASES)
    )
    val allVocab: List<VocabItem> = rawVocab.mapIndexed { index, (wordData, extra) ->
        VocabItem(
            id = "vocab_${index + 1}",
            japanese = wordData.first,
            romaji = wordData.second,
            meaning = wordData.third,
            example = extra.first,
            category = extra.second
        )
    }
}