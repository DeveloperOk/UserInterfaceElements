package com.enterprise.userinterfaceelements.presentation.view.screen.image

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import com.enterprise.userinterfaceelements.presentation.view.components.image.AppImage
import com.enterprise.userinterfaceelements.presentation.view.components.navigationbar.AppBottomNavigationBar

@Composable
fun ImageScreen(isSelected: (NavKey) -> Boolean,
                navigateToScreen: (NavKey) -> Unit) {

    Scaffold(modifier = Modifier.fillMaxSize(),
        bottomBar = { AppBottomNavigationBar(isSelected = isSelected, navigateToScreen = navigateToScreen) }
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {

            AppImage()

        }
    }


}