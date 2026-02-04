package com.example.control

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.lifecycle.ViewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.control.ui.theme.ControlTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ControlTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

/*data class Salle(
    val id: Int,
    val numero: Int,
    val taille: Int
)


class SalleViewModel : ViewModel() {
    private val _salles = mutableStateListOf<Salle>()
    val salles: List<Salle> = _salles
    private var nextId = 1

    fun ajouterSalle(numero: Int, taille: Int) {
        if (numero > 0 && taille > 0) {
            _salles.add(Salle(nextId++, numero, taille))
        }
    }

    fun supprimerSalle(salle: Salle) {
        _salles.remove(salle)
    }

    fun modifierSalle(id: Int, numero: Int, taille: Int) {
        val index = _salles.indexOfFirst { it.id == id }
        if (index != -1) {
            _salles[index] = Salle(id, numero, taille)
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SalleScreen()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalleScreen(viewModel: SalleViewModel = remember { SalleViewModel() }) {
    var numero by remember { mutableStateOf("") }
    var taille by remember { mutableStateOf("") }
    var salleEnEdition by remember { mutableStateOf<Salle?>(null) }
    var salleASupprimer by remember { mutableStateOf<Salle?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Gestion des Salles") })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    salleEnEdition = null
                    numero = ""
                    taille = ""
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nouvelle salle")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // Formulaire
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = if (salleEnEdition == null) "Ajouter une salle" else "Modifier la salle",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = numero,
                        onValueChange = { numero = it },
                        label = { Text("Numéro de salle") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = taille,
                        onValueChange = { taille = it },
                        label = { Text("Taille (places)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val num = numero.toIntOrNull()
                            val tai = taille.toIntOrNull()

                            if (num != null && tai != null) {
                                if (salleEnEdition == null) {
                                    viewModel.ajouterSalle(num, tai)
                                } else {
                                    viewModel.modifierSalle(salleEnEdition!!.id, num, tai)
                                    salleEnEdition = null
                                }
                                numero = ""
                                taille = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = numero.isNotBlank() && taille.isNotBlank()
                    ) {
                        Text(if (salleEnEdition == null) "Ajouter" else "Modifier")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "Liste des salles (${viewModel.salles.size})",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (viewModel.salles.isEmpty()) {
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
                    items(viewModel.salles) { salle ->
                        SalleItem(
                            salle = salle,
                            onDelete = { salleASupprimer = salle },
                            onEdit = {
                                salleEnEdition = salle
                                numero = salle.numero.toString()
                                taille = salle.taille.toString()
                            }
                        )
                    }
                }
            }
        }
    }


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
}*/