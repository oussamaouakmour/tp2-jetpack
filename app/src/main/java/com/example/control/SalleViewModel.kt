package com.example.control



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



class SalleViewModel : ViewModel() {
    private val _salles = MutableStateFlow<List<Salle>>(emptyList())
    val salles: StateFlow<List<Salle>> = _salles.asStateFlow()

    private var nextId = 1

    fun ajouterSalle(numero: Int, taille: Int) {
        viewModelScope.launch {
            if (numero > 0 && taille > 0) {
                val nouvelleSalle = Salle(nextId++, numero, taille)
                _salles.value = _salles.value + nouvelleSalle
            }
        }
    }

    fun supprimerSalle(salle: Salle) {
        viewModelScope.launch {
            _salles.value = _salles.value.filter { it.id != salle.id }
        }
    }

    fun modifierSalle(id: Int, numero: Int, taille: Int) {
        viewModelScope.launch {
            _salles.value = _salles.value.map {
                if (it.id == id) Salle(id, numero, taille) else it
            }
        }
    }
}