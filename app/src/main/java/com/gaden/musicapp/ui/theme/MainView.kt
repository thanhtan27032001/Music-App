package com.gaden.musicapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gaden.musicapp.MainViewModel
import com.gaden.musicapp.Screen
import com.gaden.musicapp.screenInBottomBar
import com.gaden.musicapp.screensInDrawer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView() {
    val scaffoldState = rememberScaffoldState()
    val scope: CoroutineScope = rememberCoroutineScope()
    val viewModel: MainViewModel = viewModel()

    val navController = rememberNavController()
    val entry by navController.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route
    val currentScreen = viewModel.currentScreen.value

    val title = remember { mutableStateOf(currentScreen.title) }

    val dialogOpen = remember { mutableStateOf(false) }

    Scaffold(
        scaffoldState = scaffoldState,
        drawerContent = {
            LazyColumn(
                contentPadding = WindowInsets.statusBars.asPaddingValues()
            ) {
                items(screensInDrawer) {
                    DrawerItem(
                        item = it,
                        selected = currentRoute == it.dRoute,
                    ) {
                        title.value = it.dTitle
                        scope.launch {
                            scaffoldState.drawerState.close()
                        }

                        if (it == Screen.DrawerScreen.AddAccount) {
                            dialogOpen.value = true
                        }
                        else {
                            navController.navigate(it.dRoute)
                        }
                    }
                }
            }
        },
        topBar = {
            TopAppBar(
                title = { Text(title.value) },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            // Open drawer
                            scope.launch {
                                scaffoldState.drawerState.open()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Menu"
                        )
                    }
                }
            )
        },
        bottomBar = {
            if (currentScreen is Screen.DrawerScreen
                || currentScreen == Screen.BottomScreen.Home) {
                BottomNavigation(
                    modifier = Modifier
                        .wrapContentSize()
                        .navigationBarsPadding()
                ) {
                    screenInBottomBar.forEach { item ->
                        val isSelected = currentRoute == item.bRoute
                        val tint = if (isSelected) Color.White else Color.Black
                        BottomNavigationItem(
                            selected = isSelected,
                            onClick = {
                                title.value = item.bTitle
                                navController.navigate(item.bRoute)
                            },
                            icon = {
                                Icon(
                                    painterResource(item.icon),
                                    contentDescription = item.title,
                                    tint = tint
                                )
                            },
                            label = {
                                Text(
                                    item.title,
                                    color = tint
                                )
                            },
                        )
                    }
                }
            }
        }
    ) {
        Navigation(
            navController = navController,
            viewModel = viewModel,
            padding = it
        )
        AccountDialog(dialogOpen)
    }
}

@Composable
fun DrawerItem(
    item: Screen.DrawerScreen,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val background = if (selected) Color.Gray else Color.Transparent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable(
                enabled = true,
                onClick = onClick
            )
            .background(background),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(item.icon),
            contentDescription = item.title,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            item.title,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
fun Navigation(
    navController: NavHostController,
    viewModel: MainViewModel,
    padding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Screen.DrawerScreen.Account.route
    ) {
        composable(Screen.DrawerScreen.Account.route) {
            AccountView()
        }
        composable(Screen.DrawerScreen.Subscription.route) {
            SubscriptionView()
        }
        composable(Screen.DrawerScreen.AddAccount.route) {

        }
        composable(Screen.BottomScreen.Home.bRoute) {
            HomeView()
        }
        composable(Screen.BottomScreen.Browse.bRoute) {
            BrowseView()
        }
        composable(Screen.BottomScreen.Library.bRoute) {
            LibraryView()
        }
    }
}