package com.example.control



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalleListScreen(
    viewModel: SalleViewModel,
    onAddSalle: () -> Unit,
    onEditSalle: (Salle) -> Unit
) {
    val salles by viewModel.salles.collectAsState()
    var salleASupprimer by remember { mutableStateOf<Salle?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Gestion des Salles") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddSalle) {
                Icon(Icons.Default.Add, contentDescription = "Nouvelle salle")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Liste des salles (${salles.size})",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (salles.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Aucune salle disponible")
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(salles) { salle ->
                        SalleItem(
                            salle = salle,
                            onDelete = { salleASupprimer = salle },
                            onEdit = { onEditSalle(salle) }
                        )
                    }
                }
            }
        }
    }

    // Dialog de confirmation de suppression
    if (salleASupprimer != null) {
        AlertDialog(
            onDismissRequest = { salleASupprimer = null },
            title = { Text("Confirmer la suppression") },
            text = {
                Text("Voulez-vous vraiment supprimer la salle ${salleASupprimer?.numero} ?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        salleASupprimer?.let { viewModel.supprimerSalle(it) }
                        salleASupprimer = null
                    }
                ) {
                    Text("Oui, supprimer", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { salleASupprimer = null }
                ) {
                    Text("Annuler")
                }
            }
        )
    }
}

@Composable
fun SalleItem(
    salle: Salle,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Salle N°${salle.numero}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "${salle.taille} places",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row {
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Modifier",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Supprimer",
                        tint = Color.Red
                    )
                }
            }
        }
    }
}