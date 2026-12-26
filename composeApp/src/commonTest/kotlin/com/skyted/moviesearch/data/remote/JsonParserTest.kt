package com.skyted.moviesearch.data.remote

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class JsonParserTest {

    @Test
    fun guillemets_echappes_dans_un_texte() {
        val json = JsonParser.parseObject("""{"Plot":"He said \"run\" \u00e9t\u00e9","Year":"1999"}""")
        assertEquals("He said \"run\" été", json["Plot"])
        assertEquals("1999", json["Year"])
    }

    @Test
    fun crochets_et_accolades_dans_un_titre() {
        val json = JsonParser.parseObject("""{"Search":[{"Title":"[REC] {2}"},{"Title":"Up"}]}""")
        assertEquals(listOf(mapOf("Title" to "[REC] {2}"), mapOf("Title" to "Up")), json["Search"])
    }

    @Test
    fun types_simples_et_collections_vides() {
        val json = JsonParser.parseObject(""" { "a" : 1.5e1, "b":true, "c":null, "d":[], "e":{} } """)
        assertEquals(mapOf("a" to 15.0, "b" to true, "c" to null, "d" to emptyList<Any>(), "e" to emptyMap<String, Any>()), json)
    }

    @Test
    fun json_invalide() {
        for (bad in listOf("", "{", "{\"a\":}", "[1,2", "{\"a\":1} x", "\"\\u12\"")) {
            assertFailsWith<JsonException>(bad) { JsonParser.parse(bad) }
        }
    }
}
