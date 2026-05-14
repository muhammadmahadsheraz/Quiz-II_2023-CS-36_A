package com.example.quizii.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun DetailScreen(
    title: String,
    description: String,
    content: String,
    image: String,
    source: String,
    date: String,
    url: String
) {

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(10.dp)
        )

        Text(
            text = "Source: $source",
            modifier = Modifier.padding(horizontal = 10.dp)
        )

        Text(
            text = date,
            modifier = Modifier.padding(10.dp)
        )

        Text(
            text = description,
            modifier = Modifier.padding(10.dp)
        )

        Text(
            text = content,
            modifier = Modifier.padding(10.dp)
        )

        Button(
            onClick = {

                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(url)
                )

                context.startActivity(intent)
            },
            modifier = Modifier.padding(10.dp)
        ) {

            Text("Read Full Article")
        }
    }
}