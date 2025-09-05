package com.petstore.utils

import com.petstore.models.Pet

object TestDataGenerator {
    fun generatePet(
        id: Long? = null,
        name: String = "Test Pet",
        status: Pet.Status = Pet.Status.available,
        category: Pet.Category = Pet.Category(1, "Dogs"),
        tags: List<Pet.Tag> = listOf(Pet.Tag(1, "friendly"))
    ): Pet {
        return Pet(
            id = id,
            name = name,
            status = status,
            photoUrls = listOf("https://example.com/photo.jpg"),
            category = category,
            tags = tags
        )
    }
}