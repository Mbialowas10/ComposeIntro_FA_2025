package com.mbialowas.composeintro_fa_2025

import android.R
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mbialowas.composeintro_fa_2025.ui.theme.ComposeIntro_FA_2025Theme
import kotlinx.coroutines.selects.select

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeIntro_FA_2025Theme {
                Scaffold(
                    topBar = {
                        TopAppBar(title={Text("UI Controls Demo")})
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    // fun begins here!
                    Column(modifier = Modifier.padding(innerPadding)){
//                        Counter(modifier = Modifier.padding(innerPadding))
//                        Switcher()
//                        CustomList()
//                        CipherMessage("mike")
//                        CipherMessage("Typler was not ... ")
//                        CipherMessage("some variables ")
                        UIControlsDemo()
                    }


                }
            }
        }
    }
}

@Composable
fun CipherMessage(string: String){
    Text("Greatings from ${string}")
}

@Composable
fun Counter(modifier: Modifier = Modifier){


    /**
     * kdoc example - state level variable
     * to track/remember values across recomposition.
     */
    var counter by remember{
        mutableIntStateOf(13)
    }

    Button(
        modifier = modifier,
        onClick = {
            counter += 1
            Log.i("MJB",counter.toString())
        }
    ) {
        Text(text="This button has been clicked $counter times.")
    }
}

@Composable
fun Switcher(){
    var checked = remember {
        mutableStateOf(false)
    }
    Column{
        Switch(
            checked = checked.value,
            onCheckedChange = {checked.value = it}
        )
        if(checked.value){
            Text(text="Switch is checked")
        }else{
            Text(text="Switch is not checked.")
        }
    }
}

@Composable
fun CustomList(modifier: Modifier = Modifier){
    var mod = modifier.border(
        width = 2.dp,
        color=Color.Green
    ).padding(16.dp)
    var itemsList = List(20){"Control: $it"}

    LazyColumn(modifier=modifier) {
        items(itemsList){item->
            Text(text=item,modifier=mod)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIControlsDemo(){
    /**
     *  State level variable declaration block
     */
    var text by remember{mutableStateOf("")}
    var isChecked by remember { mutableStateOf(true) }
    var gender by remember { mutableStateOf("Female") }
    var isSwitchOn by remember { mutableStateOf(false) }
    var isToggled by remember { mutableStateOf(false) }
    var sliderValue by remember { mutableStateOf(86f) }
    var dropdownExpanded by remember {mutableStateOf(false)}
    var selectedOption by remember { mutableStateOf("Option 2") }

    val dropdownItems = listOf("Option 1", "Option 2", "Option 3")
    val listItems = listOf("Item A", "Item B", "Item C", "Item D")


    Scaffold(
        topBar = {
            TopAppBar(title={Text("UI Controls Demo")})
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .wrapContentSize(Alignment.TopStart),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Welcome to the strange world of JetPack Compose?", fontSize = 10.sp)


//            TextField(
//                value = text,
//                onValueChange = { text = it },
//                label = { Text("Enter text here") },
//                modifier = Modifier.fillMaxWidth()
//            )
//            Button(
//                onClick =  {
//                    println("Button clicked with input $text")
//            }){
//                Text("Submit")
//            }
//            Icon(
//                imageVector = Icons.Default.Phone,
//                contentDescription =  "Camera",
//                modifier = Modifier.size(64.dp)
//
//            )
            Row(
               verticalAlignment = Alignment.CenterVertically
            ){
                Checkbox(
                    checked=isChecked,
                    onCheckedChange = {isChecked=it}
                )
                Text("I agree")
            }
            Text("Gender:")
            Row{
                RadioButton(
                    selected = gender == "Male",
                    onClick = { gender = "Male"}
                )
                Text("Male")
                Spacer(Modifier.width(8.dp))

                RadioButton(
                    selected = gender == "Female",
                    onClick = {gender = "Female"}
                )
                Text("Female")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(checked = isSwitchOn, onCheckedChange = { isSwitchOn = it })
                Text("Enable feature")
            }

            Button(onClick = { isToggled = !isToggled }) {
                Text(if (isToggled) "Toggle ON" else "Toggle OFF")
            }

            Text("Slider: ${sliderValue.toInt()}")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..100f
            )

            LinearProgressIndicator(
                progress = sliderValue / 100f,
                modifier = Modifier.fillMaxWidth()
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentSize(Alignment.TopStart)
            ) {
                Button(onClick = { dropdownExpanded = true }) {
                    Text(selectedOption)
                }

                DropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false },
                    modifier = Modifier.fillMaxWidth() // Optional for full width
                ) {
                    dropdownItems.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                selectedOption = option
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }


        }


    }

}


