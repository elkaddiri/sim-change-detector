package com.terragonlabs.familytree.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.terragonlabs.familytree.domain.model.Person
import com.terragonlabs.familytree.domain.repository.PersonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val totalPeople: Int = 0,
    val totalPhotos: Int = 0,
    val totalGenerations: Int = 0,
    val recentPeople: List<Person> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val personRepository: PersonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            try {
                combine(
                    personRepository.getPersonCount(),
                    personRepository.getAllPersons()
                ) { count, people ->
                    HomeUiState(
                        totalPeople = count,
                        totalPhotos = 0, // TODO: Implement photo count
                        totalGenerations = calculateGenerations(people),
                        recentPeople = people.take(5),
                        isLoading = false
                    )
                }.catch { error ->
                    _uiState.value = HomeUiState(
                        isLoading = false,
                        error = error.message
                    )
                }.collect { state ->
                    _uiState.value = state
                }
            } catch (e: Exception) {
                _uiState.value = HomeUiState(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    private fun calculateGenerations(people: List<Person>): Int {
        // Simplified calculation - can be improved with actual family tree logic
        return if (people.isEmpty()) 0 else 3
    }

    fun refresh() {
        loadDashboardData()
    }
}
