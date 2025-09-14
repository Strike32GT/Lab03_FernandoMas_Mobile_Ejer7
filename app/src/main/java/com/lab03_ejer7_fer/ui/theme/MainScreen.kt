package com.lab03_ejer7_fer.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(){
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exploracion de componentes") }
            )
        },
        bottomBar = {
            ExampleBottowmNavigation()
        },
        floatingActionButton = {
            ExampleFloatingActionButton()
        }
    ) { innerPadding->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Contenedores", style = MaterialTheme.typography.titleMedium )
            ExampleLazyColumn()
            ExampleLazyRow()
            ExampleGrid()
            ExampleCard()
            ExampleSurface()
            ExampleScaffold()

            Text("Controles", style = MaterialTheme.typography.titleMedium)
            ExampleCheckBox()
            ExampleRadioButton()
            ExampleSwitch()
            ExampleSlider()
            ExampleOutlinedTextField()
            ExampleDivider()
            ExampleProgressBar()
            ExampleFloatingActionButton()
            ExampleSnackbar()
            ExampleIcon()
            ExampleSpacer()
            ExampleTopAppBar()
            ExampleBottomNavigation()
            ExampleAlertDialog()
            ExampleDropDownMenu()
            ExampleLazyVerticalGrid()
            ExampleNavigationRail()
            ExampleTabRow()

            Text("Otros", style = MaterialTheme.typography.titleMedium)
            ExampleImage()
            ExampleChip()
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    Lab03_Ejer7_FernandoMasTheme {
        MainScreen()
    }
}
