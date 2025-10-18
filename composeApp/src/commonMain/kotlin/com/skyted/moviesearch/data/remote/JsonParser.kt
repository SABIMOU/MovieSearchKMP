package com.skyted.moviesearch.data.remote

/**
 * Simple manual JSON parser
 * Parses basic JSON strings without external libraries
 */
object JsonParser {
    
    /**
     * Extract a string value from JSON
     */
    fun extractString(json: String, key: String): String? {
        val pattern = "\"$key\":\s*\"([^\"]*)\""
        val regex = Regex(pattern)
        return regex.find(json)?.groupValues?.get(1)
    }
    
    /**
     * Extract an array from JSON
     */
    fun extractArray(json: String, key: String): List<String>? {
        val pattern = "\"$key\":\s*\[([^\]]*)\]"
        val regex = Regex(pattern)
        val arrayContent = regex.find(json)?.groupValues?.get(1) ?: return null
        
        if (arrayContent.isBlank()) return emptyList()
        
        // Extract objects within the array
        val objectPattern = "(\{[^}]*\})"
        val objectRegex = Regex(objectPattern)
        return objectRegex.findAll(arrayContent).map { it.value }.toList()
    }
    
    /**
     * Check if response is successful
     */
    fun isSuccessResponse(json: String): Boolean {
        return extractString(json, "Response") == "True"
    }
}
