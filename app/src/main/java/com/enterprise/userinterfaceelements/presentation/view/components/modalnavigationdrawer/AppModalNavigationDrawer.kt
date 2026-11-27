package com.enterprise.userinterfaceelements.presentation.view.components.modalnavigationdrawer

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.enterprise.userinterfaceelements.R
import com.enterprise.userinterfaceelements.presentation.navigation.AppNavigation
import com.enterprise.userinterfaceelements.presentation.navigation.AppNavigationScreens
import com.enterprise.userinterfaceelements.presentation.navigation.navigateToScreenIfScreenIsNotAlreadyAtTop
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@Composable
fun AppModalNavigationDrawer(
    activityFinisher: () -> Unit
) {

    //With rememberNavBackStack, backstack survives the configuration changes such as screen rotation etc.
    val backStack = rememberNavBackStack(
        //NavigationStartScreen
        AppNavigationScreens.SplashScreenRoute
    )

    val scope = rememberCoroutineScope()
    val drawerLocked = rememberSaveable { mutableStateOf(false) }

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed,
        confirmStateChange = { newValue ->
            !drawerLocked.value || newValue == DrawerValue.Closed
        }
    )

    ModalNavigationDrawer(
        modifier = Modifier.fillMaxSize(),
        drawerState = drawerState,
        gesturesEnabled = !drawerLocked.value,
        drawerContent = { DrawerOfModalNavigationDrawer(scope = scope, drawerState = drawerState,
            isSelected = { inputScreen ->
                val selected = backStack.lastOrNull()?.let{ currentScreen ->  currentScreen::class == inputScreen::class}?:false
                selected
            },
            navigateToScreen = { destinationScreen ->
                backStack.navigateToScreenIfScreenIsNotAlreadyAtTop(route = destinationScreen)
            }
        )
        },
        content = { ContentOfModalNavigationDrawer(backStack = backStack, drawerLocked = drawerLocked, drawerState = drawerState,activityFinisher = activityFinisher) })

}

@Composable
fun DrawerOfModalNavigationDrawer(
    scope: CoroutineScope,
    drawerState: DrawerState,
    isSelected: (NavKey) -> Boolean,
    navigateToScreen: (NavKey) -> Unit,
) {


    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(color = Color.White)
            .fillMaxHeight()
            .width(280.dp)
            .systemBarsPadding()
            .padding(10.dp)
            .verticalScroll(rememberScrollState())
    ){

        AppDrawerItem(selected = isSelected(AppNavigationScreens.DialogScreenRoute),
            title = stringResource(id = R.string.drawer_item_dialog),
            onClick = {
                navigateToScreen(AppNavigationScreens.DialogScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.TabsScreenRoute),
            title = stringResource(id = R.string.drawer_item_tabs),
            onClick = {
                navigateToScreen(AppNavigationScreens.TabsScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.CanvasScreenRoute),
            title = stringResource(id = R.string.drawer_item_canvas),
            onClick = {
                navigateToScreen(AppNavigationScreens.CanvasScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.AndroidViewScreenRoute),
            title = stringResource(id = R.string.drawer_item_android_view),
            onClick = {
                navigateToScreen(AppNavigationScreens.AndroidViewScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.SnackbarScreenRoute),
            title = stringResource(id = R.string.drawer_item_snackbar),
            onClick = {
                navigateToScreen(AppNavigationScreens.SnackbarScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.PullToRefreshBoxScreenRoute),
            title = stringResource(id = R.string.drawer_item_pull_to_refresh_box),
            onClick = {
                navigateToScreen(AppNavigationScreens.PullToRefreshBoxScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.LazyGridScreenRoute),
            title = stringResource(id = R.string.drawer_item_lazy_grid),
            onClick = {
                navigateToScreen(AppNavigationScreens.LazyGridScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.DropdownMenuScreenRoute),
            title = stringResource(id = R.string.drawer_item_dropdown_menu),
            onClick = {
                navigateToScreen(AppNavigationScreens.DropdownMenuScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.TextFieldScreenRoute),
            title = stringResource(id = R.string.drawer_item_textfield),
            onClick = {
                navigateToScreen(AppNavigationScreens.TextFieldScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.ImageScreenRoute),
            title = stringResource(id = R.string.drawer_item_image),
            onClick = {
                navigateToScreen(AppNavigationScreens.ImageScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.TextScreenRoute),
            title = stringResource(id = R.string.drawer_item_text),
            onClick = {
                navigateToScreen(AppNavigationScreens.TextScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.ButtonScreenRoute),
            title = stringResource(id = R.string.drawer_item_button),
            onClick = {
                navigateToScreen(AppNavigationScreens.ButtonScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.TopAppBarScreenRoute),
            title = stringResource(id = R.string.drawer_item_top_app_bar),
            onClick = {
                navigateToScreen(AppNavigationScreens.TopAppBarScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.LazyColumnScreenRoute),
            title = stringResource(id = R.string.drawer_item_lazy_column),
            onClick = {
                navigateToScreen(AppNavigationScreens.LazyColumnScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.DateAndTimePickersScreenRoute),
            title = stringResource(id = R.string.drawer_item_date_and_time_pickers),
            onClick = {
                navigateToScreen(AppNavigationScreens.DateAndTimePickersScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.PagerScreenRoute),
            title = stringResource(id = R.string.drawer_item_pager),
            onClick = {
                navigateToScreen(AppNavigationScreens.PagerScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.BadgedBoxScreenRoute),
            title = stringResource(id = R.string.drawer_item_badged_box),
            onClick = {
                navigateToScreen(AppNavigationScreens.BadgedBoxScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.ConstraintLayoutScreenRoute),
            title = stringResource(id = R.string.drawer_item_constraint_layout),
            onClick = {
                navigateToScreen(AppNavigationScreens.ConstraintLayoutScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.BottomSheetScreenRoute),
            title = stringResource(id = R.string.drawer_item_bottom_sheet),
            onClick = {
                navigateToScreen(AppNavigationScreens.BottomSheetScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.ProgressIndicatorScreenRoute),
            title = stringResource(id = R.string.drawer_item_progress_indicator),
            onClick = {
                navigateToScreen(AppNavigationScreens.ProgressIndicatorScreenRoute)
                scope.launch { drawerState.close() }
            })

        Spacer(modifier = Modifier.height(5.dp))

        AppDrawerItem(selected = isSelected(AppNavigationScreens.VariousElementsScreenRoute),
            title = stringResource(id = R.string.drawer_item_various_elements),
            onClick = {
                navigateToScreen(AppNavigationScreens.VariousElementsScreenRoute)
                scope.launch { drawerState.close() }
            })


    }
}

@Composable
fun AppDrawerItem(selected: Boolean,
                  title: String,
                  onClick: () -> Unit){

    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .fillMaxWidth()
            .background(if(selected) Color.Green else Color.Yellow, RoundedCornerShape(5.dp))
            .border(2.dp, if(selected) Color.Blue else Color.Cyan, RoundedCornerShape(5.dp))
            .padding(5.dp)
            .clickable {
                onClick()
            }){

        Text(text = title, color = if(selected) Color.White else Color.Black)

    }

}


@Composable
fun ContentOfModalNavigationDrawer(
    backStack: NavBackStack<NavKey>,
    drawerLocked: MutableState<Boolean>,
    drawerState: DrawerState,
    activityFinisher: () -> Unit
) {

    AppNavigation(backStack = backStack, drawerLocked = drawerLocked, drawerState = drawerState,activityFinisher = activityFinisher)

}

