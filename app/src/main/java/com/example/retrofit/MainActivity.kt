package com.example.retrofit
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.retrofit.ui.theme.network.RetrofitExampleData

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(modifier = Modifier.fillMaxSize()) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title ={
                                Text(
                                    text = "Retrofit App",
                                    style = MaterialTheme.typography.titleLarge
                                    )
                            }
                        )
                    }
                ) {
                    innerPadding->
                    val viewmodel : RetrofitExampleViewmodel  = viewModel(factory = RetrofitExampleViewmodel.factory)
                    HomeScreen(
                        retrofitExampleUIState = viewmodel.uiState,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
            }
        }
    }

@Composable
fun HomeScreen(
    retrofitExampleUIState : RetrofitExampleViewmodel.RetrofitExampleUIState,
    modifier :  Modifier = Modifier
){
    when(retrofitExampleUIState){
        is RetrofitExampleViewmodel.RetrofitExampleUIState.Loading->
            LoadingScreen()
        is RetrofitExampleViewmodel.RetrofitExampleUIState.Error->
            ErrorScreen("Error")
        is RetrofitExampleViewmodel.RetrofitExampleUIState.Success->
            SuccessScreen(
                retrofitExampleUIState.post,
                modifier = modifier
            )
    }


}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LoadingScreen(){
    Box(
        modifier = Modifier.fillMaxSize() ,
        contentAlignment = Alignment.Center
    ) {

        CircularWavyProgressIndicator()

    }
}
@Composable
fun ErrorScreen(msg : String){
Box(
    modifier = Modifier
        .fillMaxSize() ,
    contentAlignment = Alignment.Center ){
Text(
    text  = msg,
    color = Color.Red
)

}
}
@Composable
fun SuccessScreen(post : List<RetrofitExampleData> , modifier  : Modifier = Modifier){

    LazyColumn(modifier = modifier.fillMaxSize().padding(horizontal = 8.dp)) {
        items(post){
            post->
            Card(
                modifier =  Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = post.title,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .padding(vertical = 8.dp),
                        thickness = 4.dp
                    )
                    Text(
                        text = post.body,
                        color = Color.Green,
                        fontWeight = FontWeight.Bold

                    )
                }

            }
        }
    }
}



@Preview
@Composable
fun ErrorScreenPreview(){
LoadingScreen()
}

