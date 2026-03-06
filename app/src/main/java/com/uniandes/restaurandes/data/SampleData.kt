package com.uniandes.restaurandes.data

import androidx.compose.runtime.mutableStateListOf
import com.uniandes.restaurandes.Restaurant
import com.uniandes.restaurandes.Review

object SampleData {
    val restaurants = mutableStateListOf(
        Restaurant(
            id = 1,
            name = "Randys Hamburguesas & Steaks",
            category = "Americana",
            rating = 4.7,
            priceLevel = "$$",
            isOpen = true,
            description = "Deliciosas hamburguesas y carnes a la parrilla. Especialidad en cortes importados y hamburguesas artesanales con ingredientes frescos. Ambiente acogedor ideal para compartir con amigos y familia.",
            location = "Calle 19 #1-37, Bogotá",
            hours = "11:30 AM - 6:30 PM",
            phone = "+57 300 123 4567",
            imageUrl = "https://randys.com.co/wp-content/uploads/2020/11/Combo-suprema-2020-min.png",
            reviewCount = 23,
            isFavorite = true
        ),
        Restaurant(
            id = 2,
            name = "Ajonjolí",
            category = "Casero",
            rating = 4.5,
            priceLevel = "$$$",
            isOpen = true,
            description = "Comida colombiana casera con recetas tradicionales. Platos típicos preparados como en casa, con ingredientes frescos y de la región. Ambiente familiar y acogedor.",
            location = "Carrera 1 #18A-70, Bogotá",
            hours = "12:00 PM - 9:00 PM",
            phone = "+57 300 234 5678",
            imageUrl = "https://cdn.colombia.com/sdi/2025/03/31/bandeja-paisa-es-uno-de-los-mejores-platos-del-mundo-1280227.jpg",
            reviewCount = 18,
            isFavorite = false
        ),
        Restaurant(
            id = 3,
            name = "La Puerta Falsa",
            category = "Tradicional",
            rating = 4.8,
            priceLevel = "$",
            isOpen = false,
            description = "Restaurante tradicional bogotano desde 1816. Especialidad en tamales, chocolate santafereño y almojábanas. Una experiencia auténtica de la cocina capitalina.",
            location = "Calle 11 #6-50, Bogotá",
            hours = "7:00 AM - 3:00 PM",
            phone = "+57 300 345 6789",
            imageUrl = "https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=800&q=80",
            reviewCount = 156,
            isFavorite = false
        ),
        Restaurant(
            id = 4,
            name = "Crepes & Waffles",
            category = "Postres",
            rating = 4.6,
            priceLevel = "$$",
            isOpen = true,
            description = "Cadena colombiana especializada en crepes dulces y salados, waffles y helados artesanales. Amplia variedad de opciones para todos los gustos.",
            location = "Calle 19 #3-25, Bogotá",
            hours = "11:00 AM - 10:00 PM",
            phone = "+57 300 456 7890",
            imageUrl = "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?auto=format&fit=crop&w=800&q=80",
            reviewCount = 89,
            isFavorite = false
        )
    )
    
    fun toggleFavorite(restaurantId: Int) {
        val index = restaurants.indexOfFirst { it.id == restaurantId }
        if (index != -1) {
            val restaurant = restaurants[index]
            restaurants[index] = restaurant.copy(isFavorite = !restaurant.isFavorite)
        }
    }
    
    val reviews = listOf(
        Review(
            id = 1,
            restaurantId = 1,
            userName = "Juan Martinez",
            rating = 5.0,
            comment = "Great burgers! The steak was perfectly cooked and the service was excellent. Highly recommended for meat lovers.",
            daysAgo = "2 days ago",
            userInitials = "JM"
        ),
        Review(
            id = 2,
            restaurantId = 1,
            userName = "Maria Rodriguez",
            rating = 4.5,
            comment = "Very good food, generous portions. The only downside was the wait time during peak hours.",
            daysAgo = "1 week ago",
            userInitials = "MR"
        ),
        Review(
            id = 3,
            restaurantId = 1,
            userName = "Carlos Lopez",
            rating = 4.7,
            comment = "Amazing place! The burgers are huge and delicious. Great atmosphere and friendly staff.",
            daysAgo = "2 weeks ago",
            userInitials = "CL"
        )
    )
}
