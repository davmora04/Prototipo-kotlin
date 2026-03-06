package com.uniandes.restaurandes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.uniandes.restaurandes.data.SampleData
import com.uniandes.restaurandes.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComparisonScreen(
    restaurant1Id: Int = 1,
    restaurant2Id: Int = 2,
    onBackClick: () -> Unit,
    onViewDetails1: () -> Unit = {},
    onViewDetails2: () -> Unit = {}
) {
    val restaurant1 = SampleData.restaurants.find { it.id == restaurant1Id }
    val restaurant2 = SampleData.restaurants.find { it.id == restaurant2Id }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Compare") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(selectedTab = 0)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Background)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Comparing 2 restaurants",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Restaurant 1
                if (restaurant1 != null) {
                    ComparisonCard(
                        restaurant = restaurant1,
                        onViewDetails = onViewDetails1,
                        isWinner = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                
                // Restaurant 2
                if (restaurant2 != null) {
                    ComparisonCard(
                        restaurant = restaurant2,
                        onViewDetails = onViewDetails2,
                        isWinner = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun ComparisonCard(
    restaurant: com.uniandes.restaurandes.Restaurant,
    onViewDetails: () -> Unit,
    isWinner: Boolean,
    modifier: Modifier = Modifier
) {
    val priceLevelValue = restaurant.priceLevel.length
    val distanceKm = if (restaurant.id == 1) 1.2 else 2.8
    
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            // Image placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(BorderLight),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = restaurant.name.take(2).uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    color = TextSecondary
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = restaurant.name,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                maxLines = 1
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Metrics
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Rating
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Primary
                        )
                        Text(
                            text = " ${restaurant.rating}",
                            style = MaterialTheme.typography.titleMedium,
                            color = Primary
                        )
                    }
                    if (isWinner && restaurant.rating >= 4.7) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = "Winner",
                            modifier = Modifier.size(12.dp),
                            tint = StatusOpen
                        )
                    }
                }
                
                // Price
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "$",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Text(
                            text = " ${restaurant.priceLevel}",
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary
                        )
                    }
                    if (isWinner && priceLevelValue < 3) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = "Winner",
                            modifier = Modifier.size(12.dp),
                            tint = StatusOpen
                        )
                    }
                }
                
                // Distance
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = TextSecondary
                        )
                        Text(
                            text = " $distanceKm km",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary
                        )
                    }
                    if (isWinner && distanceKm < 2.0) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = "Winner",
                            modifier = Modifier.size(12.dp),
                            tint = StatusOpen
                        )
                    }
                }
                
                // Status
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(if (restaurant.isOpen) StatusOpen else StatusClosed)
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (restaurant.isOpen) "Open" else "Closed",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                }
                
                // Reviews
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.RateReview,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = TextSecondary
                    )
                    Text(
                        text = " ${restaurant.reviewCount} reviews",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Button(
                onClick = onViewDetails,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("View Details", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
