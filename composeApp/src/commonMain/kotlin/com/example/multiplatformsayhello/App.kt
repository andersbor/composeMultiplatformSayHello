package com.example.multiplatformsayhello

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import multiplatformsayhello.composeapp.generated.resources.Res
import multiplatformsayhello.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Say hello") }
                )
            }
        ) { innerPadding ->
            //OriginalExample()
            //SayHello(modifier = Modifier.safeContentPadding())
            //SayHello(modifier = Modifier.padding(innerPadding))
            CollectWords(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun SayHello(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(8.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Name") }
        )
        Button(
            onClick = {
                name = name.trim()
                message = if (name.isEmpty()) "Please enter a name" else "Hello, $name!"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Say hello")
        }
        Text(message)
    }
}

@Composable
private fun CollectWords(modifier: Modifier = Modifier) {
    val words = remember { mutableStateListOf<String>() }
    var currentWord by remember { mutableStateOf("") }
    var displayedResult by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(8.dp)) {
        OutlinedTextField(
            value = currentWord,
            onValueChange = { currentWord = it },
            label = { Text("Enter a word") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = {
                // TODO check if the word is not empty
                words.add(currentWord)
                currentWord = ""
            }) { Text("Add") }
            Button(onClick = {
                words.clear()
                currentWord = ""
            }) { Text("Clear") }
            Button(onClick = { displayedResult = words.joinToString() }) {
                Text("Show")
            }
        }
        Text(displayedResult)
    }
}

@Composable
private fun OriginalExample() {
    var showContent by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(onClick = { showContent = !showContent }) {
            Text("Click me!")
        }
        AnimatedVisibility(showContent) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(Res.drawable.compose_multiplatform), null)
                Text("Compose: $greeting")
            }
        }
    }
}