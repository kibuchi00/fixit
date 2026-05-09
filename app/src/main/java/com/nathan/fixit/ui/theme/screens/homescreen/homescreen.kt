package com.nathan.fixit.ui.theme.screens.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.nathan.fixit.navigation.ROUTE_HOME
import com.nathan.fixit.navigation.ROUTE_LOGIN
import com.nathan.fixit.navigation.ROUTE_PROVIDERS
import com.nathan.fixit.navigation.ROUTE_REGISTER
import com.nathan.fixit.ui.theme.FixitTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA)) // Light clean background
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = "Fixit",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Choose an option to proceed",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        val dashboardItems = listOf(
            DashboardItemData("Services", Icons.AutoMirrored.Filled.List, ROUTE_PROVIDERS, Color(0xFF4CAF50)),
            DashboardItemData("Login", Icons.Default.Person, ROUTE_LOGIN, Color(0xFF2196F3)),
            DashboardItemData("Register", Icons.Default.AccountCircle, ROUTE_REGISTER, Color(0xFFFF9800)),
            DashboardItemData("Profile", Icons.Default.Face, ROUTE_HOME, Color(0xFFE91E63)),
            DashboardItemData("Settings", Icons.Default.Settings, ROUTE_HOME, Color(0xFF607D8B))
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(dashboardItems) { item ->
                DashboardItem(item) {
                    navController.navigate(item.route)
                }
            }
        }
    }
}

data class DashboardItemData(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val color: Color
)

@Composable
fun DashboardItem(item: DashboardItemData, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                modifier = Modifier.size(48.dp),
                tint = item.color
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = item.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    FixitTheme {
        HomeScreen(rememberNavController())
    }
}
