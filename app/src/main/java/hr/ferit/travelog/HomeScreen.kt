package hr.ferit.travelog


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private val sampleTrips = listOf(
    Trip(1, "Pariz", "Francuska", "12.06.2025.", "Šetnja uz Seinu i posjet Louvreu.", 5),
    Trip(2, "Rim", "Italija", "03.09.2024.", "Koloseum, fontana di Trevi i puno tjestenine.", 4),
    Trip(3, "Prag", "Češka", "20.12.2023.", "Božićno tržnice i Karlov most.", 5),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("TraveLog") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: dodavanje putovanja */ }) {
                Icon(Icons.Default.Add, contentDescription = "Dodaj putovanje")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleTrips) { trip -> TripCard(trip) }
        }
    }
}

@Composable
fun TripCard(trip: Trip) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${trip.city}, ${trip.country}",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = trip.date,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = trip.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(8.dp))
            Row {
                repeat(5) { index ->
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = if (index < trip.rating)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.outlineVariant
                    )
                }
            }
        }
    }
}