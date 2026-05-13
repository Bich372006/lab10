package com.example.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F5F5)
                ) {
                    InventoryApp()
                }
            }
        }
    }
}

data class Item(
    val name: String,
    val price: String,
    val quantity: String
)

@Composable
fun InventoryApp() {

    var showAddScreen by rememberSaveable {
        mutableStateOf(false)
    }

    val itemList = remember {

        mutableStateListOf(
            Item("Apples", "$15.45", "5 in stock"),
            Item("Oranges", "$5.00", "6 in stock"),
            Item("Strawberry", "$7.00", "8 in stock")
        )
    }

    if (showAddScreen) {

        AddItemScreen(

            onBack = {
                showAddScreen = false
            },

            onSave = { item ->
                itemList.add(item)
                showAddScreen = false
            }
        )

    } else {

        InventoryScreen(

            items = itemList,

            onAddClick = {
                showAddScreen = true
            }
        )
    }
}

@Composable
fun InventoryScreen(
    items: List<Item>,
    onAddClick: () -> Unit
) {

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddClick,
                containerColor = Color(0xFF7B3FE4)
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.White
                )
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Inventory",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(items) { item ->

                    ItemCard(item)
                }
            }
        }
    }
}

@Composable
fun ItemCard(item: Item) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = item.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = item.quantity,
                    color = Color.Gray
                )
            }

            Text(
                text = item.price,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF7B3FE4)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    onBack: () -> Unit,
    onSave: (Item) -> Unit
) {

    var itemName by rememberSaveable {
        mutableStateOf("")
    }

    var itemPrice by rememberSaveable {
        mutableStateOf("")
    }

    var itemQuantity by rememberSaveable {
        mutableStateOf("")
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Add Item")
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBack
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            verticalArrangement = Arrangement.Center
        ) {

            OutlinedTextField(
                value = itemName,

                onValueChange = {
                    itemName = it
                },

                label = {
                    Text("Item Name")
                },

                singleLine = true,

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = itemPrice,

                onValueChange = {
                    itemPrice = it
                },

                label = {
                    Text("Price")
                },

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),

                singleLine = true,

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = itemQuantity,

                onValueChange = {
                    itemQuantity = it
                },

                label = {
                    Text("Quantity")
                },

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),

                singleLine = true,

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(

                onClick = {

                    if (
                        itemName.isNotBlank() &&
                        itemPrice.isNotBlank() &&
                        itemQuantity.isNotBlank()
                    ) {

                        onSave(
                            Item(
                                name = itemName,
                                price = "$$itemPrice",
                                quantity = "$itemQuantity in stock"
                            )
                        )
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7B3FE4)
                )
            ) {

                Text(
                    text = "Save Item",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
        }
    }
}