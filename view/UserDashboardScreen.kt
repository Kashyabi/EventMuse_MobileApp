package com.example.eventmuseindividual.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eventmuseindividual.ui.theme.*

@Composable
fun UserDashboardScreen(
    userName: String = "Maya",
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            Surface(
                tonalElevation = 8.dp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BottomNavTab(title = "Home", icon = Icons.Default.Home, selected = selectedTab == 0) { selectedTab = 0 }
                    BottomNavTab(title = "Events", icon = Icons.Default.Event, selected = selectedTab == 1) { selectedTab = 1 }
                    BottomNavTab(title = "Guests", icon = Icons.Default.Group, selected = selectedTab == 2) { selectedTab = 2 }
                    BottomNavTab(title = "Budget", icon = Icons.Default.Payment, selected = selectedTab == 3) { selectedTab = 3 }
                    BottomNavTab(title = "More", icon = Icons.Default.MoreHoriz, selected = selectedTab == 4) { selectedTab = 4 }
                }
            }
        }
    ) { paddingVals ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(paddingVals)
        ) {
            when (selectedTab) {
                0 -> DashboardHomeContent(userName = userName, onLogout = onLogout, onNavigateToEvents = { selectedTab = 1 })
                1 -> EventsScreenContent(onTabSelected = { selectedTab = it })
                2 -> SimplePlaceholderScreen(title = "Guests", subtitle = "Manage invitees and RSVPs.")
                3 -> SimplePlaceholderScreen(title = "Budget", subtitle = "Track expenses and allocations.")
                4 -> SimplePlaceholderScreen(title = "More", subtitle = "Settings and profile options.")
            }
        }
    }
}

@Composable
fun DashboardHomeContent(
    userName: String,
    onLogout: () -> Unit,
    onNavigateToEvents: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FC))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header with Greeting & Avatar
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text("Hi, $userName", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(2.dp))
                Text("Here's how your events look today.", fontSize = 13.sp, color = InkSoft)
            }

            Box(
                Modifier
                    .size(40.dp)
                    .background(Color(0xFFECE6F0), CircleShape)
                    .clickable { onLogout() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    userName.take(2).uppercase(),
                    color = PurpleDark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }

        // 2x2 Metric Cards Grid
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xFFE2DCF7),
                    title = "Active events",
                    value = "3",
                    icon = Icons.Default.Event
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xFFFFDDE6),
                    title = "Invited guests",
                    value = "104",
                    icon = Icons.Default.Group
                )
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xFFFFEFEA),
                    title = "Total budgets",
                    value = "$18,450",
                    icon = Icons.Default.Payment
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xFFE8DEF8),
                    title = "Avg. readiness",
                    value = "78%",
                    icon = Icons.Default.DateRange
                )
            }
        }

        // Create New Event Button
        Button(
            onClick = onNavigateToEvents,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleDark)
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Create New Event", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(Modifier.height(4.dp))

        // Upcoming Events Section
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Upcoming Events", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("View all", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = PurpleDark, modifier = Modifier.clickable { onNavigateToEvents() })
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            EventCard(
                title = "Summer Garden Gala",
                details = "Jun 14, 2026 · 64 guests · Conservatory",
                progress = 0.82f,
                progressText = "82%"
            )
            EventCard(
                title = "Product Launch Brunch",
                details = "Jul 08, 2026 · 24 guests · Loft 9",
                progress = 0.75f,
                progressText = "75%"
            )
            EventCard(
                title = "Annual Studio Retreat",
                details = "Aug 22, 2026 · 16 guests · Pine Lodge",
                progress = 0.58f,
                progressText = "58%"
            )
        }
    }
}

@Composable
fun EventsScreenContent(onTabSelected: (Int) -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FC))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text("Events & Plan B", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
            Spacer(Modifier.height(4.dp))
            Text("Manage events & rainy-day backup plans.", fontSize = 13.sp, color = InkSoft)
        }

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleDark)
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Add event", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(Modifier.height(4.dp))

        Text("My events", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            EventItemCard(
                title = "Rian's Birthday Party",
                subtitle = "Jul 19 · Garden Terrace · 32 guests",
                status = "Confirmed",
                statusColor = Color(0xFFD4EDDA),
                statusTextColor = Color(0xFF155724)
            )
            EventItemCard(
                title = "Meera's Baby Shower",
                subtitle = "Aug 02 · Sunroom Café · 28 guests",
                status = "In Prep",
                statusColor = Color(0xFFE2DCF7),
                statusTextColor = PurpleDark
            )
            EventItemCard(
                title = "Sharma Wedding Reception",
                subtitle = "Sep 18 · Grand Pavilion · 140 guests",
                status = "Planning",
                statusColor = Color(0xFFFFEEBA),
                statusTextColor = Color(0xFF856404)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text("☔ Plan B Planner", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)

        Card(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFDDE6)),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Rian's Birthday Party", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White
                    ) {
                        Text(
                            "Ready",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Ink,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    "Rain backup: Move to Indoor Atrium Hall (reserved until Jul 17)",
                    fontSize = 12.sp,
                    color = InkSoft,
                    lineHeight = 16.sp
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "Edit backup",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleDark,
                    modifier = Modifier.clickable { }
                )
            }
        }
    }
}

@Composable
fun SimplePlaceholderScreen(title: String, subtitle: String) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FC))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, fontSize = 14.sp, color = InkSoft)
    }
}

@Composable
fun MetricCard(modifier: Modifier = Modifier, backgroundColor: Color, title: String, value: String, icon: ImageVector) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(title, fontSize = 12.sp, color = InkSoft, fontWeight = FontWeight.Medium)
                Icon(imageVector = icon, contentDescription = null, tint = InkSoft, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
        }
    }
}

@Composable
fun EventCard(title: String, details: String, progress: Float, progressText: String) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Ink)
                Text(progressText, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = PurpleDark)
            }
            Spacer(Modifier.height(4.dp))
            Text(details, fontSize = 12.sp, color = InkSoft)
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = PurpleDark,
                trackColor = Color(0xFFEFECEF),
            )
        }
    }
}

@Composable
fun EventItemCard(title: String, subtitle: String, status: String, statusColor: Color, statusTextColor: Color) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Ink)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = statusColor
                ) {
                    Text(
                        status,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = statusTextColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(subtitle, fontSize = 12.sp, color = InkSoft)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    "Edit",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleDark,
                    modifier = Modifier.clickable { }
                )
                Text(
                    "Delete",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = ErrorRed,
                    modifier = Modifier.clickable { }
                )
            }
        }
    }
}

@Composable
fun BottomNavTab(title: String, icon: ImageVector, selected: Boolean, onClick: () -> Unit) {
    Column(
        Modifier
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = if (selected) PurpleDark else InkSoft,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(2.dp))
        Text(
            title,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) PurpleDark else InkSoft
        )
    }
}

@Preview(showBackground = true)
@Composable
fun UserDashboardScreenPreview() {
    EventMuseIndividualTheme {
        UserDashboardScreen(onLogout = {})
    }
}
