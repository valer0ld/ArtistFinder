package com.valer0ld.artistfinder.presentation.screens.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.presentation.components.ScaffoldBottomBar
import com.valer0ld.artistfinder.presentation.navigation.HomeNavGraph
import com.valer0ld.artistfinder.presentation.navigation.NavBarItems
import com.valer0ld.artistfinder.presentation.navigation.NavRoutes
import com.valer0ld.artistfinder.presentation.navigation.NavigationGuard
import com.valer0ld.artistfinder.presentation.navigation.ProfileNavGraph
import com.valer0ld.artistfinder.presentation.screens.main.components.CustomBackHandler
import com.valer0ld.artistfinder.presentation.screens.main.components.ErrorSnackBar
import com.valer0ld.artistfinder.presentation.screens.rating.RatingScreen
import kotlinx.coroutines.launch

@Composable
fun MainScreen(snackBarManager: AppSnackBarManager) {
    val pagerState = rememberPagerState(pageCount = { NavBarItems.barItems.size }, initialPage = 0)
    val coroutineScope = rememberCoroutineScope()

    val homeNavController = rememberNavController()
    val profileNavController = rememberNavController()

    val navControllers = remember {
        mapOf(
            0 to homeNavController,
            1 to profileNavController,
        )
    }

    val currentPage by remember(pagerState)  { derivedStateOf{ pagerState.currentPage } }
    val currentNavController by remember(currentPage) { derivedStateOf { navControllers[currentPage] }}

    val currentBackStackEntry = currentNavController?.currentBackStackEntryAsState()?.value
    val currentDestination = currentBackStackEntry?.destination?.route

    val context = LocalContext.current

    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackBarManager, context) {
        snackBarManager.events.collect { event ->
            val result = snackBarHostState.showSnackbar(
                message = context.resources.getString(event.message),
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite
            )

            if (result == SnackbarResult.ActionPerformed){
                event.onAction()
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            ScaffoldBottomBar(
                currentDestination = currentDestination,
                selectedIndex = currentPage,
                onIconClick = { index ->
                    coroutineScope.launch {
                        if (currentPage == 1 && index == 1){
                            if (currentDestination != "profile/main") {
                                profileNavController.popBackStack()
                            }
                        }
                        else pagerState.scrollToPage(index)
                    }
                },
                onHomeClick = {
                    homeNavController.popBackStack("home", inclusive = false)
                }
            )
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
            ) { snackBarData ->

                ErrorSnackBar(snackBarData)

            }
        },
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.navigationBars
    ){ innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = 0,
            userScrollEnabled = when (currentPage){
                0 -> currentDestination == NavRoutes.Home.route
                1 -> true
                2 -> true
                else -> false
            },
        ) { page ->
            when (page){
                0 -> {
                    HomeNavGraph(
                        navController = homeNavController,
                        innerPadding = innerPadding,
                    )
                }
                1 -> {
                    ProfileNavGraph(
                        navController = profileNavController,
                        innerPadding = innerPadding,
                        onNavigationToHome = {
                            coroutineScope.launch {
                                NavigationGuard.safeNavigate{
                                    profileNavController.popBackStack()
                                    pagerState.scrollToPage(0)
                                }

                            }
                        },
                        onNavigationToHomeAndGame = {
                            coroutineScope.launch {
                                NavigationGuard.safeNavigate{
                                    profileNavController.popBackStack()
                                    pagerState.scrollToPage(0)
                                    homeNavController.navigate(NavRoutes.Game.route){
                                        launchSingleTop = true
                                    }
                                }
                            }
                        }
                    )
                }
                2 -> RatingScreen(innerPadding)
                else -> Box(Modifier.fillMaxSize(), Alignment.Center) { Text("404") }
            }

            CustomBackHandler(pagerState, navControllers)
        }
    }
}