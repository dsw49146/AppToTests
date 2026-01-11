package com.example.apptotests.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List as ListIcon
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

data class BottomItem(
    val route: Route,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(vm: PeopleViewModel) {

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomItems = listOf(
        BottomItem(Route.Home, "Home", Icons.Default.Home),
        BottomItem(Route.Add, "Dodaj", Icons.Default.Add),
        BottomItem(Route.List, "Lista", Icons.Default.ListIcon),
        BottomItem(Route.Delete, "Usuń", Icons.Default.Delete),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PeopleStore") },
                navigationIcon = {
                    val canGoBack = currentRoute != null && currentRoute != Route.Home.path
                    if (canGoBack) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Wstecz"
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                bottomItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route.path,
                        onClick = {
                            if (item.route == Route.Home) {
                                // ✅ Home ZAWSZE dostępny
                                navController.navigate(Route.Home.path) {
                                    popUpTo(Route.Home.path) { inclusive = true }
                                    launchSingleTop = true
                                }
                            } else {
                                navController.navigate(item.route.path) {
                                    popUpTo(Route.Home.path)
                                    launchSingleTop = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label
                            )
                        },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Route.Home.path,
            modifier = Modifier.padding(padding)
        ) {

            composable(Route.Home.path) {
                HomeScreen(
                    onAdd = { navController.navigate(Route.Add.path) },
                    onList = { navController.navigate(Route.List.path) },
                    onDelete = { navController.navigate(Route.Delete.path) }
                )
            }

            composable(Route.Add.path) {
                AddPersonScreen(vm = vm)
            }

            composable(Route.List.path) {
                PeopleListScreen(vm = vm)
            }

            composable(Route.Delete.path) {
                DeletePersonScreen(vm = vm)
            }
        }
    }
}
