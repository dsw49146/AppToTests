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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.apptotests.R

data class BottomItem(
    val route: Route,
    val labelRes: Int,
    val icon: ImageVector,
    val contentDescriptionRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(vm: PeopleViewModel) {

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomItems = listOf(
        BottomItem(
            route = Route.Home,
            labelRes = R.string.nav_home,
            icon = Icons.Default.Home,
            contentDescriptionRes = R.string.cd_nav_home
        ),
        BottomItem(
            route = Route.Add,
            labelRes = R.string.nav_add,
            icon = Icons.Default.Add,
            contentDescriptionRes = R.string.cd_nav_add
        ),
        BottomItem(
            route = Route.List,
            labelRes = R.string.nav_list,
            icon = Icons.Default.ListIcon,
            contentDescriptionRes = R.string.cd_nav_list
        ),
        BottomItem(
            route = Route.Delete,
            labelRes = R.string.nav_delete,
            icon = Icons.Default.Delete,
            contentDescriptionRes = R.string.cd_nav_delete
        ),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_title_people_store)) },
                navigationIcon = {
                    val canGoBack = currentRoute != null && currentRoute != Route.Home.path
                    if (canGoBack) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = stringResource(R.string.cd_back)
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
                                contentDescription = stringResource(item.contentDescriptionRes)
                            )
                        },
                        label = { Text(stringResource(item.labelRes)) }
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
