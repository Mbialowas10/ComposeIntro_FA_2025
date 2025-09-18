package com.mbialowas.composeintro_fa_2025

import android.R
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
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
                        CipherMessage("mike")
                        CipherMessage("Typler was not ... ")
                        CipherMessage("some variables ")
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
    var isToggle by remember { mutableStateOf(false) }
    var sliderValue by remember { mutableStateOf(86f) }
    var dropDownExpanded by remember {mutableStateOf(false)}
    var selectedOption by remember { mutableStateOf("Option 2") }

       
//    Scaffold(
//        topBar = {
//            TopAppBar(title={Text("UI Controls Demo")})
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .padding(16.dp)
//                .fillMaxSize()
//                .wrapContentSize(Alignment.TopStart),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            Text("Welcome to the strange world of JetPack Compose?", fontSize = 10.sp)
//
//            TextField(
//
//            )
//        }
//
//
//    }

}


