package com.example.jetpackcompose2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose2.ui.theme.JetpackCompose2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackCompose2Theme {
               MyApp()
            }
        }
    }
}


@Composable
fun MyApp(){
    Surface(modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background){
        DollarCounter()
    }
}

@Composable
fun DollarCounter(){

    val counter= remember{
        mutableStateOf(1)
    }


    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize(),
        ) {
        Text(text = "$${counter.value*100}", style = MaterialTheme.typography.labelLarge)

        Spacer(modifier = Modifier.height(180.dp))

        CustomButton{
            counter.value++
        }

//        CustomButton { a,b->   // and like this you can get actual values, a= string1, and b= string2
//            Log.d("Tag","$a $b")
//        }
    }
}

@Composable      // here we passing one function and return nothing, form like this we can call upper function.
fun CustomButton(onClick:()-> Unit){  // here we not sending any data just we sending event. just calling event not sending data if you want to send then can use below approach
    // or we can use like this ->
//fun CustomButton(onClick:(String, String)-> Unit){   // here if we want to pass the arguments then we can pass
Card(modifier = Modifier.size(120.dp).clickable{
///onClick.invoke("string1","String2") // here we will be written actual arguments
    onClick.invoke() // just calling event not sending data if you want to send then can use upper approach.
},
    shape = CircleShape, colors = CardDefaults.cardColors(Color.Blue),)  {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Text(text = "Tap", color = Color.White, style = TextStyle(color = Color.Black, fontSize = 20.sp, fontWeight = FontWeight.Bold))
    }
}
}


@Preview
@Composable
fun preview(){

}


