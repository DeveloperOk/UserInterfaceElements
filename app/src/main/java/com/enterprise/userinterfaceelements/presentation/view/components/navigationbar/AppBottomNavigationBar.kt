package com.enterprise.userinterfaceelements.presentation.view.components.navigationbar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.enterprise.userinterfaceelements.ui.theme.SelectedItemBackgroundColor


@Composable
fun AppBottomNavigationBar(
    isSelected: (NavKey) -> Boolean,
    navigateToScreen: (NavKey) -> Unit
){

    //1- The Items of Bottom Nav Bar
    val navItems = listOf(AppBottomNavigationBarItem.AppImageItem, AppBottomNavigationBarItem.AppTextItem, AppBottomNavigationBarItem.AppButtonItem)

    Row(horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().navigationBarsPadding()
            .background(color = Color.White)
            .border(width = 2.dp, color = Color.Cyan, shape = RectangleShape).
            padding(top = 5.dp, bottom = 5.dp)
        ) {

        navItems.forEachIndexed { index, item ->

            val isItemSelected = isSelected(item.route)

            AppNavigationBarItem(
                modifier = Modifier.weight(1F),
                selected = isItemSelected,
                onClick = {
                    navigateToScreen(item.route)
                },
                icon = {
                    Icon(painter = painterResource(item.iconResourceId),
                        contentDescription = stringResource( item.titleResourceId),
                        tint = if(isItemSelected) Color.Green else Color.Black) },

                label = {
                    Text(fontSize = 14.sp,
                        lineHeight = 14.sp,
                        text = stringResource( item.titleResourceId),
                        color = if(isItemSelected) Color.Green else Color.Black)
                }

            )

        }
    }

}


@Composable
fun AppNavigationBarItem(
    modifier: Modifier,
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable (() -> Unit),
    label: @Composable (() -> Unit)){

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.clickable{
            onClick()
        }
        ){

        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.background(
                color = if(selected) SelectedItemBackgroundColor else Color.Transparent,
                shape = RoundedCornerShape(10.dp)).padding(horizontal = 8.dp)){

            icon()

        }

        label()

    }

}

