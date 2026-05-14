package com.example.quizii.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.quizii.model.NewsArticle
import com.example.quizii.network.RetrofitInstance
import kotlinx.coroutines.launch

data class Country(
    val name: String,
    val code: String
)

@Composable
fun HomeScreen(
    onNewsClick: (NewsArticle) -> Unit
) {

    var articles by remember {
        mutableStateOf<List<NewsArticle>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var error by remember {
        mutableStateOf("")
    }

    var selectedCountry by remember {
        mutableStateOf("pk")
    }

    var selectedCountryName by remember {
        mutableStateOf("Pakistan")
    }

    var selectedFilter by remember {
        mutableStateOf("Latest")
    }

    val scope = rememberCoroutineScope()

    val countries = listOf(

        Country("Australia", "au"),
        Country("Brazil", "br"),
        Country("Canada", "ca"),
        Country("China", "cn"),
        Country("Egypt", "eg"),
        Country("France", "fr"),
        Country("Germany", "de"),
        Country("Greece", "gr"),
        Country("Hong Kong", "hk"),
        Country("India", "in"),
        Country("Ireland", "ie"),
        Country("Israel", "il"),
        Country("Italy", "it"),
        Country("Japan", "jp"),
        Country("Netherlands", "nl"),
        Country("Norway", "no"),
        Country("Pakistan", "pk"),
        Country("Peru", "pe"),
        Country("Philippines", "ph"),
        Country("Portugal", "pt"),
        Country("Romania", "ro"),
        Country("Russian Federation", "ru"),
        Country("Saudi Arabia", "sa"),
        Country("Singapore", "sg"),
        Country("Spain", "es"),
        Country("Sweden", "se"),
        Country("Switzerland", "ch"),
        Country("Taiwan", "tw"),
        Country("Ukraine", "ua"),
        Country("United Kingdom", "gb"),
        Country("United States", "us")

    ).sortedBy {
        it.name
    }

    fun fetchNews() {

        scope.launch {

            try {

                isLoading = true

                val response = RetrofitInstance.api.getTopHeadlines(
                    country = selectedCountry,
                    apiKey = "3185dde27999c2b889e77054ade7da29"
                )

                articles = if (selectedFilter == "Latest") {

                    response.articles.sortedByDescending {
                        it.publishedAt
                    }

                } else {

                    response.articles.sortedBy {
                        it.publishedAt
                    }
                }

                error = ""

            } catch (e: Exception) {

                error = e.message.toString()

            } finally {

                isLoading = false
            }
        }
    }

    LaunchedEffect(selectedCountry, selectedFilter) {

        fetchNews()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 14.dp)
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Top Headlines",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            CountryDropdown(
                modifier = Modifier.weight(1f),
                selectedCountry = selectedCountryName,
                countries = countries,
                onCountrySelected = { country ->

                    selectedCountryName = country.name
                    selectedCountry = country.code
                }
            )

            FilterDropdown(
                modifier = Modifier.weight(1f),
                selectedFilter = selectedFilter,
                onFilterSelected = {

                    selectedFilter = it
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        FilledTonalButton(
            onClick = {
                fetchNews()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Refresh News")
        }

        Spacer(modifier = Modifier.height(12.dp))

        when {

            isLoading -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator()
                }
            }

            error.isNotEmpty() -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            else -> {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 20.dp)
                ) {

                    items(articles) { article ->

                        NewsCard(
                            article = article,
                            onClick = {
                                onNewsClick(article)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NewsCard(
    article: NewsArticle,
    onClick: () -> Unit
) {

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(20.dp)
    ) {

        Column {

            AsyncImage(
                model = article.image,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp
                        )
                    ),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    text = article.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = article.source.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = article.publishedAt.take(10),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun CountryDropdown(
    modifier: Modifier = Modifier,
    selectedCountry: String,
    countries: List<Country>,
    onCountrySelected: (Country) -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Box(modifier = modifier) {

        OutlinedButton(
            onClick = {
                expanded = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = selectedCountry,
                maxLines = 1
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            countries.forEach { country ->

                DropdownMenuItem(
                    text = {

                        Text(country.name)
                    },
                    onClick = {

                        onCountrySelected(country)

                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun FilterDropdown(
    modifier: Modifier = Modifier,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {

    val filters = listOf(
        "Latest",
        "Oldest"
    )

    var expanded by remember {
        mutableStateOf(false)
    }

    Box(modifier = modifier) {

        OutlinedButton(
            onClick = {
                expanded = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(selectedFilter)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            filters.forEach { filter ->

                DropdownMenuItem(
                    text = {
                        Text(filter)
                    },
                    onClick = {

                        onFilterSelected(filter)

                        expanded = false
                    }
                )
            }
        }
    }
}