package com.extractor.gramatica.nlp

import java.text.Normalizer

/**
 * Conectores del discurso (y, pero, sin embargo, por lo tanto, however, as a result...) y locuciones
 * adverbiales de varias palabras (a veces, de nuevo, at least...).
 *
 * Detección por léxico + contexto: los conectores ambiguos (luego, así, first, so, since...) solo
 * cuentan cuando su posición en la oración lo indica.
 */
object Connectors {

    /** Coincidencia de un conector o locución: tokens [first, last] (ambos incluidos). */
    class Match(
        val first: Int,
        val last: Int,
        val canon: String,
        val kind: String,
        val category: Category
    )

    private class Def(
        val words: List<String>,
        val canon: String,
        val kind: String,
        val category: Category,
        val cond: Int,
        val exact: Boolean
    )

    // Condiciones de contexto
    private const val ANY = 0
    private const val CLAUSE = 1          // al inicio de oración o de cláusula
    private const val CLAUSE_COMMA = 2    // al inicio de cláusula y seguido de coma
    private const val VOWEL = 3           // "e"/"u" ante palabra que empieza por i-/o-
    private const val CLAUSE_SUBJECT = 4  // inicio de cláusula y seguido de sujeto ("so we")
    private const val SUBJECT = 5         // seguido de sujeto ("once the")
    private const val CLAUSE_NOT_DE = 6   // inicio de cláusula y sin "de" detrás ("luego de la reunión")
    private const val TEMPORAL = 7        // seguido de fecha/tiempo ("since 2010")
    private const val NOT_AFTER_ASK = 8   // no tras "saber/preguntar/ver..." ("no sé si", "ask if")
    private const val PRONOUN_NEXT = 10  // seguido de pronombre personal ("before you sign")
    private const val CLAUSE_OPEN = 9     // inicio de cláusula, con coma detrás o sin sustantivo/adjetivo detrás ("Primero se lavan")

    /** Palabras de un solo token cuya tilde cambia el significado: se comparan sin normalizar. */
    private val exactWords = setOf("si", "cuando", "porque")

    /** Tipos en orden de presentación. */
    val kindOrder: List<String> = listOf(
        "Adición", "Contraste", "Concesión", "Causa", "Consecuencia", "Condición", "Finalidad",
        "Tiempo", "Orden", "Ejemplo", "Explicación", "Conclusión", "Énfasis", "Comparación",
        "Alternativa", "Referencia"
    )

    private val marks = Regex("\\p{M}+")

    private fun strip(s: String): String = marks.replace(Normalizer.normalize(s, Normalizer.Form.NFD), "")

    // ------------------------------------------------------------------ léxico (formato: "Tipo: a | b~variante@cond")

    private const val ES_CONN = """
Adición: y | e@3 | ni | además de | además | asimismo~así mismo | también | tampoco | incluso | igualmente@1 | del mismo modo~de igual modo~de igual manera~de igual forma~de la misma manera~de la misma forma | es más | más aún | por añadidura | adicionalmente@1 | no solo~no solamente | sino también | sino además | así como | análogamente@1
Contraste: pero | sino que | sino | sin embargo | no obstante | en cambio | por el contrario~por contra~al contrario | ahora bien | antes bien | eso sí | con todo | mientras que | en contraste~por contraste | a diferencia de | en lugar de | en vez de | contrariamente a
Concesión: aunque | a pesar de que | a pesar de todo | a pesar de | pese a que | pese a | si bien | aun cuando | aun así~así y todo | de todos modos~de todas formas~de todas maneras | en todo caso | en cualquier caso | por más que | por mucho que | como quiera que | bien que
Causa: porque | pues | ya que | puesto que | dado que | debido a que | debido a | a causa de que | a causa de | gracias a que | gracias a | por culpa de | en vista de que | en vista de | visto que | a raíz de | con motivo de | por motivo de | por razón de | en virtud de que | en virtud de | como consecuencia de | a consecuencia de | habida cuenta de | teniendo en cuenta que | considerando que | por cuanto
Consecuencia: por lo tanto~por tanto | por consiguiente | en consecuencia | consecuentemente@1 | así que | así pues | de modo que~de manera que~de forma que~de suerte que | de ahí que | de ahí | por eso | por ello | por esto | por esta razón~por este motivo~por tal motivo~por tal razón~por dicha razón | por lo cual | por lo que | con lo cual | como consecuencia | como resultado | o sea que | entonces@1 | así@2 | de este modo~de esta manera~de esta forma@1
Condición: si@8 | siempre y cuando | siempre que | a condición de que | a condición de | a menos que | a no ser que | con tal de que | con tal de | en caso de que | en caso de | en el caso de que | en el caso de | salvo que | excepto que | salvo si | de lo contrario | en caso contrario | de no ser así
Finalidad: para que | a fin de que | a fin de | con el fin de que | con el fin de | con el objetivo de | con el objeto de~con objeto de | con el propósito de | con la finalidad de | con la intención de | con vistas a | con miras a | en aras de | a efectos de
Tiempo: cuando | mientras tanto | mientras | entretanto | al mismo tiempo | hasta que | desde que | una vez que | cada vez que | tan pronto como | en cuanto | antes de que | después de que | luego de que | a medida que | posteriormente@1 | seguidamente@1 | simultáneamente@1 | paralelamente@1 | acto seguido
Orden: luego@6 | en primer lugar | en segundo lugar | en tercer lugar | en cuarto lugar | en último lugar | en primer término | en segundo término | por último | por una parte~por un lado~de una parte~de un lado | por otra parte~por otro lado~de otra parte~de otro lado | por su parte | para empezar~para comenzar | para terminar~para finalizar | ante todo~antes que nada | en principio@1 | primeramente@1 | después@6 | primero@9 | segundo@9 | tercero@9 | cuarto@9 | finalmente@1 | a continuación@1 | al principio@2 | al final@2
Ejemplo: por ejemplo | como por ejemplo | a modo de ejemplo | como ejemplo | tal como~tal y como | en particular | en concreto | concretamente@2 | específicamente@2 | verbigracia | pongamos por caso
Explicación: es decir | o sea | esto es@2 | a saber | dicho de otro modo~dicho de otra manera | en otras palabras~en otros términos~con otras palabras | mejor dicho | vale decir | en términos sencillos
Conclusión: en conclusión | en resumen | en síntesis | en definitiva | en suma | para concluir | para resumir | en pocas palabras | en resumidas cuentas | a modo de conclusión | a modo de resumen | al fin y al cabo | a fin de cuentas | después de todo@1 | en último término | para cerrar | resumiendo@2 | concluyendo@2 | en fin@1
Énfasis: de hecho | en efecto | en realidad | por supuesto | desde luego | por cierto | sin duda | sin lugar a dudas | claro está | sobre todo | sin ir más lejos | efectivamente@2 | ciertamente@2 | evidentemente@2 | obviamente@2 | naturalmente@2 | indudablemente@2
Comparación: igual que | al igual que | del mismo modo que~de la misma manera que~de la misma forma que | como si | cual si | en comparación con
Alternativa: o | u@3 | o bien | ya sea
Referencia: con respecto a | respecto a | respecto de | en cuanto a | en relación con | en relación a | por lo que respecta a | por lo que se refiere a | en lo que respecta a | en lo que se refiere a | en lo referente a | a propósito de | a este respecto | en lo tocante a | sobre el particular
"""

    private const val ES_ADV = """
a veces | a menudo | de repente | de pronto | de nuevo | por fin | tal vez | al menos | por lo menos | en general | por lo general | a lo mejor | de inmediato | por completo | en absoluto | de vez en cuando | cada vez más | cada vez menos | por primera vez | en seguida | poco a poco | paso a paso | más o menos | hoy en día~hoy día | por ahora | por el momento | al instante | en vano | de golpe | a la vez | en serio | de verdad | en ocasiones | una vez más
"""

    private const val EN_CONN = """
Adición: and | also | moreover | furthermore | in addition to | in addition | additionally | besides@1 | as well as | as well | along with | not only | but also | what is more | on top of that | nor
Contraste: but | however | yet@1 | on the other hand | on the contrary | in contrast to | in contrast | by contrast | conversely | whereas | while@1 | instead of | instead@1 | rather than | then again | that said
Concesión: although | though | even though | even if | despite the fact that | despite | in spite of the fact that | in spite of | nevertheless | nonetheless | notwithstanding | albeit | even so | all the same | still@2 | anyway@1 | in any case | at any rate | regardless of | be that as it may | admittedly@1 | granted@2
Causa: because of | because | since | due to | owing to | thanks to | on account of | given that | seeing that | in view of | now that | as a result of | as a consequence of | inasmuch as | considering that | for the reason that
Consecuencia: therefore | thus | hence | consequently | as a result | as a consequence | accordingly@1 | for this reason~for that reason | that is why~this is why~which is why | so@4 | in consequence | as such@1
Condición: if@8 | unless | provided that | providing that | as long as | so long as | in case of | in case | in the event of | in the event that | on condition that | otherwise | assuming that | supposing that
Finalidad: in order to | in order that | so that | so as to | for the purpose of | with the aim of | with the goal of | with a view to | lest
Tiempo: when | whenever | while | until | as soon as | once@5 | before@10 | after@10 | after that@1 | before that@1 | by the time | every time | each time | meanwhile | in the meantime | at the same time | afterwards~afterward | subsequently | simultaneously | since@7 | later@1 | soon after | shortly after | at that point | from then on
Orden: firstly | secondly | thirdly | lastly | first of all | first@9 | second@9 | third@9 | fourth@9 | next@9 | then@1 | finally@1 | to begin with | in the first place | in the second place | to start with | for a start | last but not least | at first@1 | at last@1 | at the beginning@2 | on the one hand | in the first instance
Ejemplo: for example | for instance | such as | as an example | to illustrate@2 | in particular | particularly@2 | specifically@2 | to be specific | for one thing
Explicación: that is to say | that is@2 | in other words | namely | to put it another way | put differently | in simpler terms | to put it simply | or rather
Conclusión: in conclusion | to conclude@2 | to sum up@2 | in summary | in short | in brief | in sum | overall@2 | all in all | on the whole | in the end | ultimately@2 | to summarize@2~to summarise@2 | to put it briefly | briefly@2 | in a nutshell | in essence | to recap@2 | after all@1
Énfasis: indeed | in fact | of course | actually@2 | as a matter of fact | above all | most importantly | more importantly | importantly@2 | by the way | clearly@2 | obviously@2 | certainly@2 | naturally@2 | needless to say | undoubtedly@2 | without doubt | in reality | in truth
Comparación: similarly@1 | likewise@1 | in the same way | in the same manner | equally@2 | in comparison | by comparison | just as | as if | as though | compared to | compared with | much like | in the same vein
Alternativa: or | or else | alternatively@1
Referencia: regarding | with regard to | with respect to | in regard to | as for | as regards | concerning | in terms of | when it comes to | in relation to | in connection with | with reference to | on the subject of | speaking of
"""

    private const val EN_ADV = """
at least | at all | at once | in general | so far | thus far | by far | once again | once more | no longer | from time to time | at times | every now and then | for now | as yet | right away | all the time | at the moment | over time | step by step | as usual
"""

    private val subjectLike = setOf(
        "i", "you", "he", "she", "it", "we", "they", "there", "the", "a", "an", "this", "that", "these",
        "those", "my", "our", "your", "his", "her", "their", "its", "everyone", "people", "many", "some",
        "no", "one", "nobody", "everything", "something", "someone", "most", "all", "both", "each", "every"
    )

    private val pronounSubj = setOf("i", "you", "he", "she", "it", "we", "they", "there")

    private val temporalNext = setOf(
        "then", "last", "yesterday", "today", "now", "january", "february", "march", "april", "may", "june",
        "july", "august", "september", "october", "november", "december", "monday", "tuesday", "wednesday",
        "thursday", "friday", "saturday", "sunday", "childhood", "birth", "ever"
    )

    private val askBefore = setOf(
        "se", "sabe", "sabes", "saben", "sabemos", "saber", "sabia", "sabian", "pregunta", "pregunto",
        "preguntar", "preguntaba", "preguntan", "duda", "dudo", "dudan", "dudar", "ignoro", "ignora",
        "averiguar", "averigua", "comprobar", "comprueba", "verificar", "verifica", "ver", "veremos", "veo",
        "ve", "mira", "mirar", "vea", "depende", "importa", "consultar", "consulta", "decidir", "decide",
        "know", "knows", "knew", "ask", "asked", "asks", "wonder", "wondered", "wonders", "see", "check",
        "checked", "decide", "decided", "doubt", "tell", "sure", "unsure", "unclear", "unknown"
    )

    private val leaders = setOf(
        "y", "e", "o", "u", "pero", "sino", "que", "and", "but", "or", "so", "that", "because", "if", "when"
    )

    private fun parse(src: String, category: Category, fixedKind: String?): List<Def> {
        val out = ArrayList<Def>()
        var kind = fixedKind ?: ""
        for (raw in src.lines()) {
            val line = raw.trim()
            if (line.isEmpty()) continue
            var body = line
            if (fixedKind == null) {
                val colon = line.indexOf(':')
                kind = line.substring(0, colon).trim()
                body = line.substring(colon + 1)
            }
            for (item in body.split('|')) {
                var s = item.trim()
                if (s.isEmpty()) continue
                var cond = ANY
                val at = s.lastIndexOf('@')
                if (at >= 0) {
                    cond = s.substring(at + 1).trim().toInt()
                    s = s.substring(0, at).trim()
                }
                val forms = s.split('~').map { it.trim() }
                val canon = forms[0]
                for (f in forms) {
                    val words = f.split(' ').map { strip(it) }
                    val exact = words.size == 1 && exactWords.contains(f)
                    out.add(Def(words, canon, kind, category, cond, exact))
                }
            }
        }
        return out
    }

    private fun index(defs: List<Def>): Map<String, List<Def>> {
        val m = HashMap<String, MutableList<Def>>()
        for (d in defs) m.getOrPut(d.words[0]) { ArrayList() }.add(d)
        for (l in m.values) l.sortWith(compareByDescending<Def> { it.words.size }.thenByDescending { it.cond })
        return m
    }

    private val es: Map<String, List<Def>> by lazy {
        index(parse(ES_CONN, Category.CONN, null) + parse(ES_ADV, Category.ADV, ""))
    }
    private val en: Map<String, List<Def>> by lazy {
        index(parse(EN_CONN, Category.CONN, null) + parse(EN_ADV, Category.ADV, ""))
    }

    // ------------------------------------------------------------------ detección

    fun find(tokens: List<Token>, lang: Lang): List<Match> {
        val idx = if (lang == Lang.EN) en else es
        val n = tokens.size
        val st = Array(n) { strip(tokens[it].lower) }
        val out = ArrayList<Match>()
        var i = 0
        while (i < n) {
            val cands = idx[st[i]]
            var hit: Match? = null
            if (cands != null) {
                for (d in cands) {
                    val last = i + d.words.size - 1
                    if (last >= n) continue
                    if (!sameWords(tokens, st, i, d)) continue
                    if (!condOk(tokens, st, i, last, d)) continue
                    hit = Match(i, last, d.canon, d.kind, d.category)
                    break
                }
            }
            if (hit != null) {
                out.add(hit)
                i = hit.last + 1
            } else {
                i++
            }
        }
        return out
    }

    private fun sameWords(tokens: List<Token>, st: Array<String>, i: Int, d: Def): Boolean {
        for (k in d.words.indices) {
            if (st[i + k] != d.words[k]) return false
            if (k > 0) {
                val t = tokens[i + k]
                if (t.sentenceStart || !t.gap.isBlank() || t.gap.contains('\n')) return false
            }
        }
        if (d.exact && tokens[i].lower != d.canon) return false
        return true
    }

    private fun clauseStart(tokens: List<Token>, i: Int): Boolean {
        if (i == 0) return true
        val t = tokens[i]
        if (t.sentenceStart) return true
        for (c in t.gap) {
            if (c == ',' || c == ';' || c == ':' || c == '—' || c == '–' || c == '(' || c == '"' ||
                c == '“' || c == '«'
            ) return true
        }
        return leaders.contains(tokens[i - 1].lower)
    }

    private fun commaAfter(tokens: List<Token>, last: Int): Boolean =
        last + 1 < tokens.size && tokens[last + 1].gap.contains(',')

    private fun condOk(tokens: List<Token>, st: Array<String>, i: Int, last: Int, d: Def): Boolean {
        val next: String? = if (last + 1 < tokens.size) st[last + 1] else null
        return when (d.cond) {
            ANY -> true
            CLAUSE -> clauseStart(tokens, i)
            CLAUSE_COMMA -> clauseStart(tokens, i) && commaAfter(tokens, last)
            VOWEL -> {
                if (next == null || tokens[last + 1].gap.isNotBlank()) false
                else if (d.words[0] == "e") next.startsWith("i") || (next.startsWith("hi") && !next.startsWith("hie"))
                else next.startsWith("o") || next.startsWith("ho")
            }
            CLAUSE_SUBJECT -> clauseStart(tokens, i) && next != null && subjectLike.contains(next)
            SUBJECT -> next != null && subjectLike.contains(next)
            PRONOUN_NEXT -> next != null && pronounSubj.contains(next)
            CLAUSE_NOT_DE -> clauseStart(tokens, i) && next != "de"
            NOT_AFTER_ASK -> i == 0 || !askBefore.contains(st[i - 1])
            CLAUSE_OPEN -> clauseStart(tokens, i) && (commaAfter(tokens, last) || last + 1 >= tokens.size ||
                (tokens[last + 1].pos != Pos.NOUN && tokens[last + 1].pos != Pos.ADJ))
            TEMPORAL -> next != null && (temporalNext.contains(next) || next.any { it.isDigit() })
            else -> false
        }
    }
}
