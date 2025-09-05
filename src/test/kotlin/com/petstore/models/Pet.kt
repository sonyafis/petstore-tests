package com.petstore.models

import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class Pet(
    val id: Long? = null,
    val name: String? = null,
    val status: Status? = null,
    @JsonProperty("photoUrls") val photoUrls: List<String> = listOf(),
    val category: Category? = null,
    val tags: List<Tag> = listOf()
) {
    enum class Status { available, pending, sold }
    
    data class Category(val id: Long, val name: String)
    data class Tag(val id: Long, val name: String)
    
    // Валидация объекта Pet
    fun isValid(): Boolean {
        return !name.isNullOrBlank() && status != null
    }
}