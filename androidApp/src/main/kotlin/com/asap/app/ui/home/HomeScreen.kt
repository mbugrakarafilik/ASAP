package com.asap.app.ui.home

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.MinorCrash
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asap.app.ui.home.HomeCategory.*

enum class HomeCategory {
    MAIN,
    SERVICE,
    WORKORDERLIST,
}

data class AsapModuleItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val containerColor: Color,
    val iconColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    username: String = "mbk",
    onLogoutClick: () -> Unit = {},
    onModuleClick: (String) -> Unit = {}
) {
    var currentCategory by remember { mutableStateOf(MAIN) }

    // Intercept system back button when inside a sub-category
    BackHandler(enabled = currentCategory != MAIN) {
        currentCategory = MAIN
    }

    val mainModules = listOf(
        AsapModuleItem(
            id = "new_vehicles",
            title = "Yeni Araç",
            subtitle = "Sıfır km araç satış & stok yönetimi",
            icon = Icons.Default.DirectionsCar,
            containerColor = Color(0xFFEFF6FF),
            iconColor = Color(0xFF2563EB)
        ),
        AsapModuleItem(
            id = "used_vehicles",
            title = "Kullanılmış Araç",
            subtitle = "İkinci el eksper & alım-satım",
            icon = Icons.Default.MinorCrash,
            containerColor = Color(0xFFFFF7ED),
            iconColor = Color(0xFFEA580C)
        ),
        AsapModuleItem(
            id = "service",
            title = "Servis",
            subtitle = "Periyodik bakım, onarım & randevu",
            icon = Icons.Default.Build,
            containerColor = Color(0xFFF0FDF4),
            iconColor = Color(0xFF16A34A)
        ),
        AsapModuleItem(
            id = "parts",
            title = "Yedek Parça",
            subtitle = "Orijinal yedek parça & aksesuar",
            icon = Icons.Default.Settings,
            containerColor = Color(0xFFFAF5FF),
            iconColor = Color(0xFF9333EA)
        )
    )

    val serviceSubModules = listOf(
        AsapModuleItem(
            id = "work_order_list",
            title = "İş Emri Listesi",
            subtitle = "Aktif iş emirleri & servis takibi",
            icon = Icons.AutoMirrored.Filled.Assignment,
            containerColor = Color(0xFFEFF6FF),
            iconColor = Color(0xFF2563EB),
        ),
        AsapModuleItem(
            id = "sub_work_order_list",
            title = "Alt İş Emri Listesi",
            subtitle = "İş emrine bağlı detay alt görevler",
            icon = Icons.AutoMirrored.Filled.ListAlt,
            containerColor = Color(0xFFE0F2FE),
            iconColor = Color(0xFF0284C7)
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (currentCategory == SERVICE) "Servis Modülü" else "ASAP Otomotiv",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Hoş geldiniz, $username",
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8)
                        )
                    }
                },
                navigationIcon = {
                    if (currentCategory != MAIN) {
                        IconButton(onClick = { currentCategory = MAIN }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Tüm Modüller"
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onLogoutClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Çıkış Yap"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E293B),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF8FAFC))
                .padding(16.dp)
        ) {
            // Hero / Brand Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "ASAP DELTA",
                        fontWeight = FontWeight.Black,
                        fontSize = 22.sp,
                        color = Color(0xFFFFBF00)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (currentCategory == SERVICE) "Servis & Atölye Yönetimi" else "Otomotiv Sektörünün Çözüm Ortağı",
                        fontSize = 14.sp,
                        color = Color(0xFFE2E8F0)
                    )
                }
            }

            // Header Row with Back Option if Sub-Category
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (currentCategory == SERVICE) "Servis Alt İşlemleri" else "Modüller",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                if (currentCategory != MAIN) {
                    TextButton(onClick = { currentCategory = MAIN }) {
                        Text("← Tüm Modüller", color = Color(0xFF2563EB), fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Dynamic Content Animation (Main 4 modules vs Service 2 sub-modules)
            AnimatedContent(
                targetState = currentCategory,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "CategoryTransition"
            ) { targetCategory ->
                when (targetCategory) {
                    MAIN -> {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(mainModules, key = { it.id }) { module ->
                                ModuleGridCard(
                                    module = module,
                                    onClick = {
                                        if (module.id == "service") {
                                            currentCategory = SERVICE
                                        } else {
                                            onModuleClick(module.id)
                                        }
                                    }
                                )
                            }
                        }
                    }

                    SERVICE -> {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(serviceSubModules, key = { it.id }) { module ->
                                ModuleGridCard(
                                    module = module,
                                    onClick = { onModuleClick(module.id) }
                                )
                            }
                        }
                    }

                    WORKORDERLIST -> {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(serviceSubModules, key = { it.id }) { module ->
                                ModuleGridCard(
                                    module = module,
                                    onClick = { onModuleClick(module.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuleGridCard(
    module: AsapModuleItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(module.containerColor, shape = RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = module.icon,
                    contentDescription = null,
                    tint = module.iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Column {
                Text(
                    text = module.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = Color(0xFF0F172A)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = module.subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF64748B),
                    lineHeight = 15.sp
                )
            }
        }
    }
}
