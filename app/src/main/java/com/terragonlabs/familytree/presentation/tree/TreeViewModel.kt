package com.terragonlabs.familytree.presentation.tree

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.terragonlabs.familytree.domain.model.*
import com.terragonlabs.familytree.domain.repository.PersonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TreeUiState(
    val rootPerson: Person? = null,
    val treeNodes: List<TreeNode> = emptyList(),
    val layout: TreeLayout = TreeLayout.ANCESTOR,
    val scale: Float = 1f,
    val offsetX: Float = 0f,
    val offsetY: Float = 0f,
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class TreeViewModel @Inject constructor(
    private val personRepository: PersonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TreeUiState())
    val uiState: StateFlow<TreeUiState> = _uiState.asStateFlow()

    fun loadTree(personId: String?) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)

                // If personId is null, get the first person from the database
                val person = if (personId != null) {
                    personRepository.getPersonByIdSync(personId)
                } else {
                    personRepository.getAllPersons().first().firstOrNull()
                }

                if (person != null) {
                    val nodes = buildTreeNodes(person)
                    _uiState.value = TreeUiState(
                        rootPerson = person,
                        treeNodes = nodes,
                        isLoading = false
                    )
                } else {
                    _uiState.value = TreeUiState(
                        isLoading = false,
                        error = "No people found in family tree"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = TreeUiState(
                    isLoading = false,
                    error = e.message ?: "Failed to load tree"
                )
            }
        }
    }

    private fun buildTreeNodes(rootPerson: Person): List<TreeNode> {
        // Simplified tree building - creates a basic hierarchical structure
        // In a full implementation, this would query relationships and build a complete tree
        return listOf(
            TreeNode(
                person = rootPerson,
                level = 0,
                x = 0f,
                y = 0f
            )
        )
    }

    fun changeLayout(layout: TreeLayout) {
        _uiState.value = _uiState.value.copy(layout = layout)
    }

    fun updateScale(scale: Float) {
        _uiState.value = _uiState.value.copy(scale = scale.coerceIn(0.5f, 3f))
    }

    fun updateOffset(x: Float, y: Float) {
        _uiState.value = _uiState.value.copy(offsetX = x, offsetY = y)
    }

    fun resetView() {
        _uiState.value = _uiState.value.copy(
            scale = 1f,
            offsetX = 0f,
            offsetY = 0f
        )
    }
}
