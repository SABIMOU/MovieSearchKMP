package com.skyted.moviesearch.data.remote

/**
 * Analyseur JSON écrit à la main (contrainte du test : aucune librairie externe).
 *
 * Renvoie des types Kotlin simples : Map, List, String, Double, Boolean ou null.
 */
object JsonParser {

    fun parse(json: String): Any? = Reader(json).readDocument()

    /** Analyse un document dont la racine est un objet. */
    @Suppress("UNCHECKED_CAST")
    fun parseObject(json: String): Map<String, Any?> =
        parse(json) as? Map<String, Any?> ?: throw JsonException("Un objet JSON était attendu")

    private class Reader(private val text: String) {
        private var pos = 0

        fun readDocument(): Any? {
            val value = readValue()
            skipSpaces()
            if (pos != text.length) fail("contenu inattendu après la fin")
            return value
        }

        private fun readValue(): Any? {
            skipSpaces()
            return when (peek()) {
                '{' -> readObject()
                '[' -> readArray()
                '"' -> readString()
                't' -> readLiteral("true", true)
                'f' -> readLiteral("false", false)
                'n' -> readLiteral("null", null)
                else -> readNumber()
            }
        }

        private fun readObject(): Map<String, Any?> {
            val result = LinkedHashMap<String, Any?>()
            readItems('{', '}') {
                val key = readString()
                skipSpaces()
                expect(':')
                result[key] = readValue()
            }
            return result
        }

        private fun readArray(): List<Any?> {
            val result = mutableListOf<Any?>()
            readItems('[', ']') { result += readValue() }
            return result
        }

        private fun readItems(open: Char, close: Char, readItem: () -> Unit) {
            expect(open)
            skipSpaces()
            if (peek() == close) {
                pos++
                return
            }
            while (true) {
                skipSpaces()
                readItem()
                skipSpaces()
                if (peek() == ',') {
                    pos++
                } else {
                    expect(close)
                    return
                }
            }
        }

        private fun readString(): String {
            expect('"')
            val result = StringBuilder()
            while (true) {
                when (val char = next()) {
                    '"' -> return result.toString()
                    '\\' -> result.append(readEscape())
                    else -> result.append(char)
                }
            }
        }

        private fun readEscape(): Char = when (val char = next()) {
            '"', '\\', '/' -> char
            'b' -> '\b'
            'f' -> '\u000C'
            'n' -> '\n'
            'r' -> '\r'
            't' -> '\t'
            'u' -> {
                if (pos + 4 > text.length) fail("séquence \\u incomplète")
                val code = text.substring(pos, pos + 4).toIntOrNull(16) ?: fail("séquence \\u invalide")
                pos += 4
                code.toChar()
            }
            else -> fail("échappement inconnu \\$char")
        }

        private fun readNumber(): Double {
            val start = pos
            while (pos < text.length && text[pos] in "+-.eE0123456789") pos++
            return text.substring(start, pos).toDoubleOrNull() ?: fail("valeur invalide")
        }

        private fun <T> readLiteral(literal: String, value: T): T {
            if (!text.startsWith(literal, pos)) fail("valeur invalide")
            pos += literal.length
            return value
        }

        private fun skipSpaces() {
            while (pos < text.length && text[pos].isWhitespace()) pos++
        }

        private fun peek(): Char = if (pos < text.length) text[pos] else fail("fin inattendue")

        private fun next(): Char = peek().also { pos++ }

        private fun expect(char: Char) {
            if (next() != char) fail("'$char' attendu")
        }

        private fun fail(reason: String): Nothing =
            throw JsonException("JSON invalide, position $pos : $reason")
    }
}

class JsonException(message: String) : Exception(message)
