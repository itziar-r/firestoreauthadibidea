package com.example.firestoreauthentication1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.firestoreauthentication1.ui.theme.FirestoreAuthentication1Theme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirestoreAuthentication1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val auth = FirebaseAuth.getInstance()
    val context = LocalContext.current
    Text(
        text = "Hello $name!",
        modifier = modifier
    )

    Button(
        onClick = {

            auth.signInWithEmailAndPassword("itziar.r@fptxurdinaga.com", "1234567")
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Ongi etorri!", Toast.LENGTH_SHORT).show()

                    } else {
                        Toast.makeText(context, "Errorea: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Saioa hasi")
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirestoreAuthentication1Theme {
        Greeting("Android")
    }
}