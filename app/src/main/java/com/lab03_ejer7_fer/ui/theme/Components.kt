package com.lab03_ejer7_fer.ui.theme


import com.lab03_ejer7_fer.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.res.*
import androidx.compose.ui.tooling.preview.*
import androidx.compose.ui.unit.*

@Composable
fun ExampleLazyColumn() {
    LazyColumn {
        items (5){ index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn(){
    ExampleLazyColumn()
}

@Composable
fun ExampleCheckBox() {
    var checked by remember{ mutableStateOf(false) }
    Checkbox(
        checked=checked,
        onCheckedChange = {checked=it}
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckBox() {
    ExampleCheckBox()
}


/*
Controladores
*/

@Composable
fun ExampleAlertDialog() {
    var show by remember { mutableStateOf(true)}
    if(show){
        AlertDialog(
            onDismissRequest = {show=false},
            title = {Text("titulo")},
            text = {Text("Esto es una alerta")},
            confirmButton = {
                Button(onClick = {show=false}) {Text("OK")}
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() {
    ExampleAlertDialog()
}

@Composable
fun ExampleSlider() {
    var value by remember { mutableStateOf(50f) }
    Slider(value = value, onValueChange = {value=it}, valueRange = 0f..100f)
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider(){
    ExampleSlider()
}

@Composable
fun ExampleRadioButton() {
    var selected by remember { mutableStateOf(false) }
    RadioButton(selected=selected, onClick = {selected=!selected})
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton(){
    ExampleRadioButton()
}

@Composable
fun ExampleSwitch() {
    var state by remember { mutableStateOf(false) }
    Switch(checked = state, onCheckedChange = {state=it})
}

@Preview(showBackground = true)
@Composable
fun PreviewSwitch(){
    ExampleSwitch()
}

@Composable
fun ExampleProgressBar() {
    CircularProgressIndicator()
}

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar(){
    ExampleProgressBar()
}

@Composable
fun ExampleImage() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "Ejemplo Imagen",
        modifier = Modifier.size(80.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewImage(){
    ExampleImage()
}

@Composable
fun ExampleCard() {
    Card(modifier = Modifier.padding(8.dp)) {
        Text("Soy un card", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard(){
    ExampleCard()
}

@Composable
fun ExampleFloatingActionButton() {
    FloatingActionButton(onClick = {}) {
        Text("+")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFloatingActionButton(){
    ExampleFloatingActionButton()
}


@Composable
fun ExampleOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = {text=it}, label = {Text("Nombre")})
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField(){
    ExampleOutlinedTextField()
}

@Composable
fun ExampleDivider() {
    Column {
        Text("Arriba")
        Divider()
        Text("Abajo")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDivider(){
    ExampleDivider()
}

@Composable
fun ExampleSnackbar() {
    Snackbar{Text("Este es un Snackbar")}
}


@Preview(showBackground = true)
@Composable
fun PreviewSnackbar(){
    ExampleSnackbar()
}

@Composable
fun ExampleLazyRow() {
    LazyRow {
        items(5) { index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}


@Composable
fun ExampleGrid(){
    Column {
        Row {
            Text("A", modifier = Modifier.padding(8.dp))
            Text("B", modifier = Modifier.padding(8.dp))
        }
        Row {
            Text("C", modifier = Modifier.padding(8.dp))
            Text("D", modifier = Modifier.padding(8.dp))
        }
    }
}



@Composable
fun ExampleSurface() {
    Surface(
        shadowElevation = 4.dp,
        modifier = Modifier.padding(8.dp)
    ){
        Text("Contenido dentro de Surface", modifier = Modifier.padding(8.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleScaffold() {
    Scaffold(
        topBar={
            TopAppBar(title = {Text("TopAppBar dentro de un Scaffold")})},
        content = { innerPading ->
            Text("Contenido Principal", modifier = Modifier.padding(innerPading))
        }
    )
}

@Composable
fun ExampleIcon() {
    Icon(
        imageVector = Icons.Default.Home,
        contentDescription = "Ejemplo Icono"
    )
}

@Composable
fun ExampleSpacer() {
    Column {
        Text("Text1")
        Spacer(modifier = Modifier.size(20.dp))
        Text("Text 2 con espacio")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleTopAppBar() {
    TopAppBar(
        title = {Text("Soy un TopAppBar")}
    )
}

@Composable
fun ExampleBottowmNavigation() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home,"Home")},
            label = {Text("Home")}
        )
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Default.Favorite, contentDescription = "Fav")},
            label = {Text("Fav")}
        )
    }
}

@Composable
fun ExampleDropDownMenu() {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Button(onClick = {expanded=true}) { Text("Mostrar menu")}
        DropdownMenu(expanded = expanded, onDismissRequest = {expanded=false}) {
            DropdownMenuItem(text = {Text("Opcion 1")}, onClick = {expanded=false})
            DropdownMenuItem(text = {Text("Opcion 2")}, onClick = {expanded=false})
        }
    }
}

@Composable
fun ExampleLazyVerticalGrid() {
    LazyVerticalGrid(columns = GridCells.Fixed(2))
    {
        items(4){ index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun ExampleNavigationRail() {
    NavigationRail {
        NavigationRailItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Default.Home, contentDescription = "Home")}
        )
        NavigationRailItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Default.Favorite, contentDescription = "Favorite")}
        )
    }
}

@Composable
fun ExampleTabRow() {
    var selectedTab by remember { mutableStateOf(0) }
    val titles = listOf("Tab1","tab2","Tab3")
    Column {
        TabRow(selectedTabIndex = selectedTab) {
            titles.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = {selectedTab = index},
                    text = {Text(title)}
                )
            }
        }
        Text("Contenido de ${titles[selectedTab]}", modifier = Modifier.padding(16.dp))
    }
}


@Composable
fun ExampleBottomNavigation() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Default.Home, contentDescription = "Home")},
            label = {Text("Home")}
        )
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Default.Favorite, contentDescription = "Fav")},
            label = {Text("fav")}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNavigation() {
    ExampleBottomNavigation()
}


@Composable
fun ExampleChip() {
    AssistChip(
        onClick = {},
        label = {Text("Soy un chip")}
    )
}

