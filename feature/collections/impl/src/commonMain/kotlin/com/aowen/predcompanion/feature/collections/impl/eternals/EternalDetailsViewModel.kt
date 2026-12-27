package com.aowen.predcompanion.feature.collections.impl.eternals

import com.aowen.predcompanion.feature.collections.impl.resources.feature_collections_eternal_details_error
import com.aowen.predcompanion.feature.collections.impl.resources.Res
import org.jetbrains.compose.resources.StringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aowen.predcompanion.core.data.repository.eternals.EternalRepository
import com.aowen.predcompanion.feature.collections.impl.ui.data.toDetailsUi
import com.aowen.predcompanion.feature.collections.impl.ui.model.EternalDetailsUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface EternalDetailsUiState {
    data object Loading: EternalDetailsUiState
    data class Loaded(val content: EternalDetailsUiModel) : EternalDetailsUiState
    data class Error(val messageResId: StringResource) : EternalDetailsUiState
}

class EternalDetailsViewModel(
    private val eternalId: String,
    private val eternalRepository: EternalRepository
) : ViewModel() {

    private var _uiState = MutableStateFlow<EternalDetailsUiState>(EternalDetailsUiState.Loading)
    val uiState: StateFlow<EternalDetailsUiState> = _uiState

    init {
        initViewModel()
    }

    fun reloadDetails() {
        initViewModel()
    }

    private fun initViewModel() {
        viewModelScope.launch {
            val eternalDetails =  eternalRepository.getEternalById(eternalId)
            if(eternalDetails != null) {
                _uiState.value = EternalDetailsUiState.Loaded(
                    content = eternalDetails.toDetailsUi()
                )
            } else {
                _uiState.value = EternalDetailsUiState.Error(
                    messageResId = Res.string.feature_collections_eternal_details_error
                )
            }
        }
    }


}