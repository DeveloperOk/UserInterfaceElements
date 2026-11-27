package com.enterprise.userinterfaceelements.presentation.navigation

import androidx.compose.material3.DrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.enterprise.userinterfaceelements.presentation.view.screen.androidview.AndroidViewScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.badgedbox.BadgedBoxScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.bottomsheet.BottomSheetScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.button.ButtonScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.canvas.CanvasScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.constraintlayout.ConstraintLayoutScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.dateandtimepicker.DateAndTimePickersScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.dialog.DialogScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.dropdownmenu.DropdownMenuScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.image.ImageScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.lazycolumn.LazyColumnScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.lazygrid.LazyGridScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.pager.PagerScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.progressindicator.ProgressIndicatorScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.pulltorefreshbox.PullToRefreshBoxScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.snackbar.SnackbarScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.splash.SplashScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.tabs.TabsScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.text.TextScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.textfield.TextFieldScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.topappbar.TopAppBarScreen
import com.enterprise.userinterfaceelements.presentation.view.screen.variouselements.VariousElementsScreen


@Composable
fun AppNavigation(
    backStack: NavBackStack<NavKey>,
    drawerLocked: MutableState<Boolean>,
    drawerState: DrawerState,
    activityFinisher: () -> Unit
) {

    NavDisplay(
        backStack = backStack,

        onBack = { backStack.removeLastOrNull() },

        //In order to clear viewmodel, on navigation back
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            mainScreens(backStack = backStack, drawerState = drawerState)

            otherScreens(backStack = backStack,
                drawerLocked = drawerLocked,
                activityFinisher = activityFinisher)

        }

    )

}

//backstack Extension Function
fun NavBackStack<NavKey>.navigateToScreenIfScreenIsNotAlreadyAtTop(
    route: NavKey
) {
    val currentScreen = lastOrNull()

    if ((currentScreen == null) || (currentScreen::class != route::class)) {
        add(route)
    }
}

private fun EntryProviderScope<NavKey>.mainScreens(backStack: NavBackStack<NavKey>, drawerState: DrawerState) {
    entry<AppNavigationScreens.ImageScreenRoute> {
        ImageScreen(
            isSelected = { inputScreen ->
                val selected = backStack.lastOrNull()?.let{ currentScreen -> currentScreen::class == inputScreen::class }?:false
                selected
            },
            navigateToScreen = { destinationScreen ->
                backStack.navigateToScreenIfScreenIsNotAlreadyAtTop(route = destinationScreen)
            })
    }

    entry<AppNavigationScreens.TextScreenRoute> {
        TextScreen(drawerState = drawerState,
            isSelected = { inputScreen ->
                val selected = backStack.lastOrNull()?.let{ currentScreen -> currentScreen::class == inputScreen::class }?:false
                selected
            },
            navigateToScreen = { destinationScreen ->
                backStack.navigateToScreenIfScreenIsNotAlreadyAtTop(route = destinationScreen)
            })
    }

    entry<AppNavigationScreens.ButtonScreenRoute> {
        ButtonScreen(
            isSelected = { inputScreen ->
                val selected = backStack.lastOrNull()?.let{ currentScreen -> currentScreen::class == inputScreen::class }?:false
                selected
            },
            navigateToScreen = { destinationScreen ->
                backStack.navigateToScreenIfScreenIsNotAlreadyAtTop(route = destinationScreen)
            })
    }
}


private fun EntryProviderScope<NavKey>.otherScreens(backStack: NavBackStack<NavKey>,
                                                    drawerLocked: MutableState<Boolean>,
                                                    activityFinisher: () -> Unit){

    entry<AppNavigationScreens.SplashScreenRoute> {
        SplashScreen(drawerLocked = drawerLocked, navigateToMainScreen = {

            backStack.navigateToScreenIfScreenIsNotAlreadyAtTop(route = AppNavigationScreens.TextScreenRoute)
            backStack.removeAt(0)

        })
    }

    entry<AppNavigationScreens.TopAppBarScreenRoute> {
        TopAppBarScreen(navigateBack = {

            backStack.removeLastOrNull()

        })
    }

    entry<AppNavigationScreens.LazyColumnScreenRoute> {
        LazyColumnScreen()
    }

    entry<AppNavigationScreens.PagerScreenRoute> {
        PagerScreen()
    }

    entry<AppNavigationScreens.TextFieldScreenRoute> {
        TextFieldScreen()
    }

    entry<AppNavigationScreens.DialogScreenRoute> {
        DialogScreen(activityFinisher = activityFinisher)
    }

    entry<AppNavigationScreens.LazyGridScreenRoute> {
        LazyGridScreen()
    }

    entry<AppNavigationScreens.BadgedBoxScreenRoute> {
        BadgedBoxScreen()
    }

    entry<AppNavigationScreens.TabsScreenRoute> {
        TabsScreen()
    }

    entry<AppNavigationScreens.ConstraintLayoutScreenRoute> {
        ConstraintLayoutScreen()
    }

    entry<AppNavigationScreens.CanvasScreenRoute> {
        CanvasScreen()
    }

    entry<AppNavigationScreens.AndroidViewScreenRoute> {
        AndroidViewScreen()
    }

    entry<AppNavigationScreens.ProgressIndicatorScreenRoute> {
        ProgressIndicatorScreen()
    }

    entry<AppNavigationScreens.VariousElementsScreenRoute> {
        VariousElementsScreen()
    }

    entry<AppNavigationScreens.SnackbarScreenRoute> {
        SnackbarScreen()
    }

    entry<AppNavigationScreens.PullToRefreshBoxScreenRoute> {
        PullToRefreshBoxScreen()
    }

    entry<AppNavigationScreens.BottomSheetScreenRoute> {
        BottomSheetScreen()
    }

    entry<AppNavigationScreens.DropdownMenuScreenRoute> {
        DropdownMenuScreen()
    }

    entry<AppNavigationScreens.DateAndTimePickersScreenRoute> {
        DateAndTimePickersScreen()
    }

}