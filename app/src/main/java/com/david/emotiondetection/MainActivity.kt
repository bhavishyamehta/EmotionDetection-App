package com.david.emotiondetection

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.david.emotiondetection.ui.camera.CameraScreen
import com.david.emotiondetection.ui.chat.ChatScreen
import com.david.emotiondetection.ui.navigation.NavRoute
import com.david.emotiondetection.ui.navigation.Routes
import com.david.emotiondetection.ui.theme.EmotionDetectionTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    sealed class BottomNavItem(val route: NavRoute, val icon: Int) {
        object Camera : BottomNavItem(Routes.Camera, R.drawable.camera)
        object Chat : BottomNavItem(Routes.Chat, R.drawable.chat)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EmotionDetectionTheme {

                val shouldShowBottomBar = remember { mutableStateOf(false) }

                val navItems = listOf(
                    BottomNavItem.Camera,
                    BottomNavItem.Chat
                )

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        val currentRoute =
                            navController.currentBackStackEntryAsState().value?.destination

                        AnimatedVisibility(visible = shouldShowBottomBar.value) {
                            NavigationBar(
                                containerColor = Color.White,
                                modifier = Modifier.padding(0.dp)
                            ) {
                                navItems.forEach { item ->
                                    val selected =
                                        currentRoute?.hierarchy?.any { it.route == item.route::class.qualifiedName } == true
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = {
                                            navController.navigate(item.route)
                                        },
                                        icon = {
                                            Box(modifier = Modifier.size(48.dp)) {
                                                Icon(
                                                    painter = painterResource(item.icon),
                                                    contentDescription = null,
                                                    tint = if (selected) MaterialTheme.colorScheme.primary else Color.Gray,
                                                    modifier = Modifier.align(Alignment.Center)
                                                )

                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = BottomNavItem.Camera.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<Routes.Camera> {
                            shouldShowBottomBar.value = true
                            CameraScreen(navController)
                        }

                        composable<Routes.Chat> {
                            shouldShowBottomBar.value = true
                            ChatScreen(navController)
                        }
                    }
                }

            }
        }
    }
}
