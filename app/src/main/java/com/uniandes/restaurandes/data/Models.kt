package com.uniandes.restaurandes

data class Restaurant(
    val id: Int,
    val name: String,
    val category: String,
    val rating: Double,
    val priceLevel: String,
    val isOpen: Boolean,
    val description: String,
    val location: String,
    val hours: String,
    val phone: String,
    val imageUrl: String,
    val reviewCount: Int,
    val isFavorite: Boolean = false
)

data class Review(
    val id: Int,
    val restaurantId: Int,
    val userName: String,
    val rating: Double,
    val comment: String,
    val daysAgo: String,
    val userInitials: String
)
