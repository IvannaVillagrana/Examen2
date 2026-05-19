package com.example.examen2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen2.data.Character
import com.example.examen2.data.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class CharacterState {
    object Loading : CharacterState()
    data class Success(val characters: List<Character>) : CharacterState()
    data class Error(val message: String) : CharacterState()
}

class CharacterViewModel : ViewModel() {
    private val _state = MutableStateFlow<CharacterState>(CharacterState.Loading)
    val state: StateFlow<CharacterState> = _state

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        _state.value = CharacterState.Loading
        viewModelScope.launch {
            try {
                val characters = RetrofitInstance.api.getCharacters()
                _state.value = CharacterState.Success(characters)
            } catch (e: Exception) {
                _state.value = CharacterState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}
